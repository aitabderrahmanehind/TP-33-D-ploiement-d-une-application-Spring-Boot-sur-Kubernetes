# TP 33 : Déploiement d'une application Spring Boot sur Kubernetes

## 🎯 Objectif
Ce projet démontre comment conteneuriser une application **Spring Boot** et l'orchestrer à l'aide de **Kubernetes (K8s)**. L'architecture repose sur un déploiement répliqué et une configuration dynamique.

## ⚙️ Architecture
- **Statut de l'App** : Un microservice simple exposant un endpoint de santé et d'information.
- **Orchestration** : Kubernetes gère le cycle de vie des pods (2 replicas).
- **Configuration** : `ConfigMap` utilisée pour injecter des variables d'environnement (Message de bienvenue).

## 🚀 Guide Rapide

### 1. Build de l'Application & Image Docker
```bash
# Compiler le JAR
mvn clean package

# Construire l'image Docker
docker build -t demo-k8s:v1 .
```

### 2. Déploiement sur le Cluster (Minikube / K3s)
Appliquer les ressources K8s dans l'ordre suivant :
```bash
# 1. Charger la configuration
kubectl apply -f k8s/configmap.yaml

# 2. Créer le déploiement (Pods)
kubectl apply -f k8s/deployment.yaml

# 3. Exposer le service
kubectl apply -f k8s/service.yaml
```

### 3. Accès à l'Application
Vérifier l'endpoint :
`GET http://<K8S_IP>:<NODE_PORT>/api/v1/status`

## 📊 Monitoring
Utilisez `kubectl get pods` et `kubectl logs -f <pod_name>` pour observer les logs personnalisés ajoutés dans `K8sStatusController`.
