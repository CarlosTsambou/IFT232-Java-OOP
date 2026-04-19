# IFT232 — Méthodes de conception orientée objet (Java)
**Université de Sherbrooke — Hiver 2025**  
Chargé de cours : Mikael Fortin

> Série de laboratoires et de devoirs couvrant les fondements de la programmation orientée objet en Java, le refactoring, les tests unitaires et les patrons de conception GoF (Gang of Four).

---

## 🗂️ Structure du dépôt

```
IFT232/
├── labo1/          # Base de l'orienté objet — hiérarchie de classes (Dessin)
├── labo2/          # Tests unitaires JUnit — algèbre linéaire (Vecteur, Matrice)
├── labo3/          # Refactoring partie 1 — VideoStore (extraction de méthodes)
├── labo4/          # Refactoring partie 2 — VideoStore (patron Strategy implicite)
├── labo5/          # Patron Observer — réseau social (Celebrity / Follower)
├── labo6/          # Patron Template Method + Factory Method — ChatBot
├── labo7/          # Patron Command + Factory — éditeur de texte avec Undo/Redo
├── jarvis/         # Devoir 1 — Jarvis : types primitifs et Rectangle
└── jarvis__1_/     # Devoir 2 — Jarvis : héritage, mutateurs, closures
```

---

## 📚 Contenu détaillé

### Labo 1 — Base de l'orienté objet
**Concepts :** Classes abstraites, héritage, polymorphisme, composition  
**Projet :** Hiérarchie de formes géométriques (`Dessin`, `DessinCompose`, `Polygone`, `Ligne`, `NuagePoints`)  
- Utilisation du polymorphisme pour dessiner différentes formes via une interface commune
- Composition d'objets (`DessinCompose` contient plusieurs `Dessin`)

---

### Labo 2 — Tests unitaires avec JUnit
**Concepts :** Tests unitaires, JUnit 4, cas limites, assertions  
**Projet :** Bibliothèque d'algèbre linéaire (`Vecteur`, `Matrice`, `Equation`)  
- Tests complets avec `@Before`, `@Test`, `assertEquals`, `assertThrows`
- Couverture des cas normaux **et** des cas d'erreur (ex. : taille inadmissible)
- Tests ajoutés par Carlos : `testNotEqualsDifferentLength`, `testSousVecteurTailleInadmissible`, `testVecteurNul`

---

### Labo 3 — Refactoring partie 1
**Concepts :** Refactoring, extraction de méthodes, séparation des responsabilités  
**Projet :** Système de location de vidéos (`VideoStore`) inspiré du livre *Refactoring* de Martin Fowler  
- Décomposition d'une méthode monolithique `statement()` en méthodes cohérentes
- Introduction du patron **Template Method** : `Statement` (abstraite) → `EnglishStatement`, `FrenchStatement`
- Tests de régression (`StoreTest`, `CustomerTest`, `RentalTest`)

---

### Labo 4 — Refactoring partie 2
**Concepts :** Refactoring avancé, déplacement de responsabilités, hiérarchie de prix  
**Projet :** Extension du VideoStore avec une hiérarchie de prix (`Price`, `PriceDate`)  
- Extraction de la logique de calcul de prix dans une hiérarchie dédiée
- Application du principe **Single Responsibility** et **Open/Closed**

---

### Labo 5 — Patron Observer
**Concepts :** Observer (GoF), Veto Observer, couplage faible  
**Projet :** Réseau social simulé avec célébrités et abonnés  
- `Sujet` (abstrait) → `SocialMediaCelebrity` : gère une liste de `Follower`
- Variantes d'observateurs : `Fanboy`, `Hater`, `Troll`, `Reposter`, `SerialReposter`, `PressAgent`
- Extension avec **Veto Observer** : un `VetoFollower` peut bloquer une notification
- Notification sélective selon le type d'abonné

---

### Labo 6 — Patron Template Method + Factory Method
**Concepts :** Template Method (GoF), Factory Method (GoF), Strategy (GoF)  
**Projet :** Système de sessions ChatBot avec profils comportementaux  
- `Session` (classe de base) définit le squelette de l'algorithme → `CasualSession`, `SeductionSession`, `TrollSession`
- `createChatBot()`, `createCheckBehavior()`, `createWaitBehavior()` : Factory Methods surchargées dans les sous-classes
- Comportements interchangeables (`CheckBehaviorPatient`, `CheckBehaviorImpatient`, etc.) — proche du patron Strategy

---

### Labo 7 — Patron Command + Factory
**Concepts :** Command (GoF), Factory (GoF), Undo/Redo, Observer  
**Projet :** Éditeur de texte avec historique de commandes  
- Interface `Command` → commandes concrètes : `CopyCommand`, `CutCommand`, `PasteCommand`, `MajCommand`, `UndoCommand`, `RedoCommand`...
- `CommandFactory` centralise la création et garantit l'unicité des instances (proche Flyweight)
- `CommandLog` maintient l'historique pour Undo/Redo
- `DocumentObserver` pour la mise à jour automatique de la vue

---

### Devoir 1 & 2 — Projet Jarvis
**Concepts :** Interpréteur, hiérarchie de types, héritage, closures  
**Projet :** Interpréteur de langage Jarvis avec types atomiques  
- Hiérarchie complète : `AbstractAtom` → `IntAtom`, `BoolAtom`, `StringAtom`, `ListAtom`, `DictionnaryAtom`, `ClosureAtom`...
- Opérations primitives polymorphes pour entiers et booléens
- Devoir 2 : ajout de `OperatorNewFunction`, `OperatorSetFunction`, héritage étendu

---

## 🧩 Patrons de conception couverts

| Patron | Labo | Description |
|--------|------|-------------|
| **Template Method** | Labo 3, 6 | Squelette d'algorithme défini dans la classe parente |
| **Factory Method** | Labo 6, 7 | Délégation de la création d'objets aux sous-classes |
| **Observer** | Labo 5, 7 | Notification automatique des dépendants |
| **Command** | Labo 7 | Encapsulation d'actions avec support Undo/Redo |
| **Strategy** | Labo 4, 6 | Comportements interchangeables à l'exécution |
| **Veto Observer** | Labo 5 | Extension de l'Observer avec mécanisme de veto |

---

## 🛠️ Technologies

- **Langage :** Java (JDK 11+)
- **Tests :** JUnit 4
- **IDE :** Eclipse / IntelliJ IDEA
- **Paradigme :** Programmation orientée objet, patrons de conception GoF

---

## ▶️ Exécution

Chaque laboratoire est un projet Java autonome. Pour l'exécuter dans Eclipse :

```
1. File → Import → Existing Projects into Workspace
2. Sélectionner le dossier du laboratoire
3. Run As → Java Application (ou JUnit Test pour labo2)
```

Pour compiler et tester en ligne de commande (labo2) :
```bash
javac -cp .:junit-4.13.jar src/labo2/tests/TestVecteur.java
java -cp .:junit-4.13.jar org.junit.runner.JUnitCore labo2.tests.TestVecteur
```

---

## 👤 Auteur

**Carlos Tsambou Jiofack**  
Maîtrise en génie logiciel — Université de Sherbrooke  
[github.com/CarlosTsambou](https://github.com/CarlosTsambou)
