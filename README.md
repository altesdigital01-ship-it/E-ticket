# E-Ticket BF 🇧🇫

E-Ticket BF est une application Android moderne pour la réservation de billets de bus et la gestion de colis au Burkina Faso.

## 🚀 Fonctionnalités

- **Réservation de billets** : Recherchez des trajets, sélectionnez vos sièges et réservez en quelques clics.
- **Gestion de colis** : Expédiez et suivez vos colis en temps réel.
- **Chatbot Intelligent** : Un assistant hybride (FAQ locale + IA via OpenAI).
- **Suivi en temps réel** : Visualisez la position des bus sur Google Maps.
- **Paiements Mobiles** : Intégration Orange Money et Moov Money.
- **Authentification Sécurisée** : Firebase Auth (OTP).

## 🏛 Architecture : Base Admin Centrale + Firebase

L'application utilise une base de données officielle des transporteurs du Burkina Faso (**SOGEBAF, TSR, Rakieta, STMB, etc.**).

1. **Base Admin (PostgreSQL/Supabase)** : Source de vérité pour les données administratives (RCCM, IFU, contacts).
2. **Firebase Firestore** : Données temps réel pour l'application mobile.
3. **Synchronisation** : L'Admin valide les sociétés qui sont ensuite poussées vers Firebase.

### Sécurité des données
- **Lecture** : Publique pour les voyageurs.
- **Écriture** : Réservée aux `ADMIN` authentifiés.

## 🛠 Stack Technique

- **Langage** : Kotlin
- **UI** : Jetpack Compose (Material 3)
- **Architecture** : Clean Architecture
- **Injection de Dépendances** : Hilt
- **Backend** : Firebase (Firestore, Auth, Messaging)
- **Réseau** : Retrofit + OkHttp

## 🎨 Thème Visuel
- **Primaire** : Vert (#0E693D) - Espoir et Burkina Faso.
- **Secondaire** : Orange (#F57C00) - Énergie.
- **Fond** : Gris clair (#F8F9FA).

---
Développé avec ❤️ pour faciliter le transport au Burkina Faso.
