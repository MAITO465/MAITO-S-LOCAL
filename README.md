# MAITO'S LOCAL GeoTracker Pro 🌍

> ### Auteur : AIT OURAJLI MOHAMED

GeoTracker Pro est un mini-projet (inspiré du TP de géolocalisation) permettant de récupérer les coordonnées géographiques d'un smartphone Android et de les envoyer vers un serveur PHP distant pour les stocker dans une base de données MySQL.

## 📸 Aperçu de l'application

![Screenshot GeoTracker Pro](screenshot.png)

## 🏗️ Architecture du projet

Le projet est divisé en deux grandes parties :

1. **`android_app/` (Frontend Mobile)** : 
   - Développé en Java natif.
   - Utilise `LocationManager` pour récupérer le GPS.
   - Utilise la librairie **Volley** pour envoyer des requêtes HTTP POST.
   - Une interface graphique soignée utilisant `ConstraintLayout` et `CardView`.

2. **`backend/` (Serveur et Base de données)** :
   - Développé en PHP orienté objet.
   - Modèle MVC simplifié (Models, DAO, Services, Configuration).
   - PDO pour sécuriser les interactions avec MySQL.
   - Script SQL pour générer la structure de la base de données (`geo_tracking_db`).

## 🚀 Installation & Utilisation

### 1. Configuration du Serveur (Backend)
- Installez et lancez **XAMPP / WAMP / LAMP**.
- Importez le fichier `backend/database.sql` dans **phpMyAdmin** pour créer la base `geo_tracking_db` et la table `device_location`.
- Placez le dossier `backend` à la racine de votre serveur web (ex: `htdocs/MAITO-S-LOCAL/backend`).
- Vérifiez que le fichier `api_save_location.php` est accessible via un navigateur ou Postman.

### 2. Configuration de l'Application Mobile (Android)
- Ouvrez le projet `android_app/` dans **Android Studio**.
- Modifiez l'URL de l'API dans le fichier `MainActivity.java` :
  ```java
  private final String API_ENDPOINT = "http://VOTRE_ADRESSE_IP_LOCALE/MAITO-S-LOCAL/backend/api_save_location.php";
  ```
- Compilez et lancez l'application sur un émulateur ou un téléphone physique.
- Acceptez les permissions de localisation et de lecture d'état du téléphone.
- La position s'affichera à l'écran et sera automatiquement transmise au serveur !

## 🛡️ Respect des permissions Android
Le projet demande et vérifie dynamiquement (au Runtime) les permissions suivantes :
- `ACCESS_FINE_LOCATION` : Pour la puce GPS (haute précision).
- `ACCESS_COARSE_LOCATION` : Pour le réseau mobile/Wi-Fi (basse précision).
- `READ_PHONE_STATE` : Pour récupérer un identifiant unique (utilisé à des fins académiques dans ce TP).
- `INTERNET` : Pour envoyer les requêtes Volley au backend.

---
*Projet réalisé dans le cadre d'un laboratoire de développement mobile.*
