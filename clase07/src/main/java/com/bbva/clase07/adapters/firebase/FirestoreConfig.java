package com.bbva.clase07.adapters.firebase;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.util.List;

/**
 * Configuración de Firebase Firestore.
 * Inicializa FirebaseApp y expone el bean Firestore para uso en la aplicación.
 * Esta configuración es opcional - solo se activa si las credenciales están disponibles.
 */
@Configuration
@ConditionalOnProperty(name = "firebase.credentials")
public class FirestoreConfig {
    
    @Value("${firebase.credentials}")
    private Resource credentialsResource;
    
    @Value("${firebase.database-url:}")
    private String databaseUrl;
    
    /**
     * Configura y expone el bean Firestore.
     * FirebaseApp se inicializa una sola vez (singleton).
     * Solo se crea si las credenciales de Firebase están configuradas.
     */
    @Bean
    @ConditionalOnProperty(name = "firebase.credentials")
    public Firestore firestore() throws IOException {
        // Verificar si FirebaseApp ya está inicializado
        List<FirebaseApp> apps = FirebaseApp.getApps();
        if (apps.isEmpty()) {
            // Configurar FirebaseOptions con las credenciales
            FirebaseOptions.Builder optionsBuilder = FirebaseOptions.builder()
                .setCredentials(GoogleCredentials.fromStream(credentialsResource.getInputStream()));
            
            // Agregar URL de base de datos si está configurada
            if (databaseUrl != null && !databaseUrl.isEmpty()) {
                optionsBuilder.setDatabaseUrl(databaseUrl);
            }
            
            // Inicializar FirebaseApp
            FirebaseApp.initializeApp(optionsBuilder.build());
        }
        
        // Retornar instancia de Firestore
        return FirestoreClient.getFirestore();
    }
}
