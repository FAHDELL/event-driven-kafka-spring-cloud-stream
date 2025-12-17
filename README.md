
# 📊 Kafka Real-Time Page Analytics

Ce projet est une **application de streaming temps réel** basée sur **Apache Kafka, Kafka Streams et Spring Cloud Stream**, avec une **visualisation en direct** via **Server-Sent Events (SSE)** et **Smoothie.js**.

---

## 🎯 Objectif

Simuler et analyser en temps réel des événements de navigation utilisateur (*PageEvent*), puis afficher les statistiques instantanément dans un tableau de bord web.

---

## 🧱 Architecture

```
[ Browser ]
     ▲
     │  SSE (/analytics)
     │
[ Spring Boot Application ]
     │
     │ Kafka Streams
     ▼
[ Kafka Topic ]
     ▲
     │
[ REST Producer (/publish) ]
```

---

## 🧩 Composants du projet

### 1️⃣ PageEvent (Modèle métier)
Représente un événement utilisateur :
- page visitée
- utilisateur
- date
- durée

```java
public record PageEvent(String name, String user, Date date, long duration) {}
```

---

### 2️⃣ Producer REST
Expose une API REST pour publier des événements dans Kafka.

```
GET /publish?name=P1
```

➡️ Génère un événement et l’envoie vers Kafka.

---

### 3️⃣ Kafka & ZooKeeper
- Kafka 3.x (avec ZooKeeper)
- Stocke et diffuse les événements
- Sert de source pour Kafka Streams

---

### 4️⃣ Kafka Streams (Analytics temps réel)
Pipeline de traitement :
- Filtrage des événements (`duration > 100`)
- Groupement par page
- Fenêtrage temporel (5 secondes)
- Comptage des événements

---

### 5️⃣ Consumer
Consomme les événements Kafka pour traitement ou affichage.

---

### 6️⃣ SSE (/analytics)
Expose un flux temps réel vers le navigateur grâce à **Server-Sent Events**.

---

### 7️⃣ Frontend (index.html)
- Connexion SSE
- Graphique temps réel avec **Smoothie.js**
- Visualisation live des statistiques

---

## ⚙️ Prérequis

- Java 11+
- Apache Kafka 3.x
- ZooKeeper
- Maven
- Navigateur web

---

## 🚀 Lancement du projet

### 1️⃣ Démarrer ZooKeeper
```bash
bin\windows\zookeeper-server-start.bat config\zookeeper.properties
```

### 2️⃣ Démarrer Kafka
```bash
bin\windows\kafka-server-start.bat config\server.properties
```

### 3️⃣ Lancer l’application Spring Boot
```bash
mvn spring-boot:run
```

---

## 🧪 Tests

### Publier un événement
```
http://localhost:8080/publish?name=P1
```

### Visualiser les statistiques
```
http://localhost:8080/index.html
```

---

## 🛠 Technologies utilisées

- Java
- Spring Boot
- Spring Cloud Stream
- Kafka Streams
- Apache Kafka
- ZooKeeper
- Server-Sent Events (SSE)
- Smoothie.js
- HTML / JavaScript

---

## 📈 Cas d’usage

- Analyse temps réel
- Clickstream analytics
- Monitoring applicatif
- Event-driven systems
- Big Data streaming

---

## 📌 Auteur

👤 **Fahd ELLAHIA**

---

## 📄 Licence

Ce projet est fourni à des fins pédagogiques.
