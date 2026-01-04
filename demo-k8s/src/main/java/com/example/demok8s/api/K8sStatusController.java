package com.example.demok8s.api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.time.LocalDateTime;

/**
 * Contrôleur d'état pour la démonstration Kubernetes.
 * Fournit des informations sur le déploiement et les messages configurés.
 */
@RestController
public class K8sStatusController {

    private static final Logger logger = LoggerFactory.getLogger(K8sStatusController.class);

    @Value("${WELCOME_MSG:Default message from K8s deployment}")
    private String welcomeMessage;

    /**
     * Endpoint de statut de l'application.
     * 
     * @return Map contenant le message, le statut et l'horodatage.
     */
    @GetMapping("/api/v1/status")
    public Map<String, Object> getDeploymentStatus() {
        logger.info("📢 [K8sStatusController] Status requested at: {}", LocalDateTime.now());
        return Map.of(
                "app_name", "Kubernetes Demo App",
                "message", welcomeMessage,
                "status", "RUNNING",
                "timestamp", LocalDateTime.now().toString());
    }
}
