# CodeSprint

Application Android **100 % hors ligne** de cours accélérés pour apprendre **C, Python, PHP, Java et JavaScript** partout sans connexion Internet.

## Contenu pédagogique inclus

- **30 leçons complètes** (6 par langage) avec explications structurées, extraits de code colorés, sorties terminal et bonnes pratiques :
  - **C** : compilation GCC, types, opérateurs, conditions/boucles, fonctions, tableaux, chaînes `<string.h>`, pointeurs, `malloc/free`, `struct/enum` et fichiers `FILE*`.
  - **Python** : types dynamiques, f-strings, boucles `enumerate/zip`, `match/case`, listes/tuples/sets/dicts, compréhensions, fonctions/`*args`/lambdas, POO/`@dataclass`, exceptions, fichiers et JSON.
  - **PHP** : PHP 8 strict, chaînes, `??`/`<=>`/`match()`, tableaux et `array_map`/`filter`/`reduce`, fonctions typées, formulaires, sessions, API JSON, POO, PDO préparé et sécurité XSS/mots de passe.
  - **Java** : JVM, `StringBuilder`/text blocks, expressions `switch`, POO complète, interfaces, `record`/`enum`/`Optional`, collections, API `Stream`, fichiers NIO et `ExecutorService`.
  - **JavaScript** : `const/let`/`===`, fonctions fléchées, closures, spread/rest, déstructuration, `?.`/`??`, `map/filter/reduce`, DOM, `localStorage`, `Promise`, `async/await` et `fetch`.
- **25 exercices pratiques** (5 par langage) avec éditeur `JetBrains Mono`, barre de symboles rapides, indices, solution et validation locale instantanée.
- **40 questions de quiz interactives** (8 par langage) avec correction détaillée.
- **Multi-utilisateurs hors ligne** : profils locaux indépendants, XP, niveaux, série quotidienne, graphique d'activité 7 jours, badges et mode sombre par défaut (bascule claire disponible).

## Générer l'APK via GitHub Actions

1. Poussez ce projet sur votre dépôt GitHub (branche `main` ou `master`).
2. Ouvrez l'onglet **Actions** sur GitHub.
3. Sélectionnez l'exécution **Build Android APK**.
4. Une fois le build terminé, téléchargez l'artefact **CodeSprint-APK** contenant `app-debug.apk`.
5. Installez l'APK sur votre appareil Android (autorisez l'installation depuis des sources inconnues si nécessaire).

Vous pouvez aussi déclencher un build manuellement depuis **Actions → Build Android APK → Run workflow**.

## Compilation locale

```bash
./gradlew assembleDebug
```

L'APK généré se trouve dans `app/build/outputs/apk/debug/app-debug.apk`.

> **Note** : Si vous clonez le dépôt localement sans `debug.keystore`, générez-le depuis `debug.keystore.base64` (`base64 -d debug.keystore.base64 > debug.keystore`) ou avec `keytool`.
