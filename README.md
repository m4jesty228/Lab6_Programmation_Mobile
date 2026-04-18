# PizzaRecipes 🍕

Application Android développée dans le cadre d'un lab de développement mobile pour apprendre la gestion d'une **ListView avec Adapter personnalisé** et le passage de données entre activités.

---

## 🎯 Objectifs

- Créer un modèle métier `Produit` orienté objet
- Implémenter une interface DAO générique avec les opérations CRUD
- Gérer les données en mémoire via un service Singleton
- Afficher une liste de pizzas avec un Adapter personnalisé
- Naviguer entre activités avec passage de données
- Mettre en place un Splash Screen animé

---

## 🏗️ Structure du projet

```
com.example.pizzarecipes/
├── classes/
│   └── Produit.java              # Modèle métier (pizza)
├── dao/
│   └── IDao.java                 # Interface CRUD générique
├── service/
│   └── ProduitService.java       # Gestion des données en mémoire (Singleton)
├── adapter/
│   └── PizzaAdapter.java         # Adapter personnalisé pour la ListView
└── ui/
    ├── SplashActivity.java       # Écran de démarrage
    ├── ListPizzaActivity.java    # Liste des pizzas
    └── DetailPizzaActivity.java  # Détail d'une pizza
res/
└── layout/
    ├── activity_splash.xml
    ├── activity_list_pizza.xml
    ├── row_pizza.xml
    └── activity_detail_pizza.xml
```

---

## ⚙️ Fonctionnement

| Action | Résultat |
|--------|----------|
| Lancement de l'app | Splash Screen affiché pendant 2.5 secondes |
| Après le splash | Liste des 10 pizzas s'affiche |
| Clic sur une pizza | Écran de détail complet s'ouvre |
| Détail | Affiche image, nom, durée, prix, ingrédients, description et étapes |

---

## 🧩 Concepts clés

- **`BaseAdapter`** — adapter personnalisé pour contrôler l'affichage de chaque ligne
- **`ListView`** — composant de liste avec recycling des vues
- **`IDao<T>`** — interface générique définissant les opérations CRUD
- **Singleton** — instance unique de `ProduitService` partagée dans toute l'app
- **`Intent.putExtra()`** — passage de données entre activités
- **`getIntent().getLongExtra()`** — récupération des données dans l'activité cible
- **`Thread.sleep()`** — délai du Splash Screen avant navigation

---
## Démonstration
> 
https://github.com/user-attachments/assets/a976f378-c5b6-4963-9773-beab41a2d2dd

---
## 🛠️ Technologies utilisées

- **Langage** : Java
- **Min SDK** : API 24 (Android 7.0)
- **IDE** : Android Studio
- **Template** : Empty Views Activity

---

## 👤 Auteur

**DOSSAH Yao Landry**  
ENSA Marrakech — GCDSTE (S4)  
Module : Programmation Mobile Android avec Java
