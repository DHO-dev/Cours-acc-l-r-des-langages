package com.example.data

object CurriculumMerise {
    val lessons: List<LessonContent> = listOf(
        LessonContent(
            id = "mer_1",
            languageId = LanguageId.MERISE,
            orderIndex = 1,
            title = "Vue d'ensemble Merise & Dictionnaire",
            summary = "Séparer données et traitements sur 3 niveaux (Conceptuel, Logique, Physique) et bâtir un dictionnaire de données propre.",
            durationMinutes = 11,
            sections = listOf(
                LessonSection(
                    heading = "Les 3 niveaux d'abstraction Merise",
                    body = "Merise est une méthode d'analyse et de conception de bases de données relationnelles. Elle évite de coder les tables trop tôt en séparant clairement le QUOI (métier), le COMMENT LOGIQUE (relationnel) et le COMMENT TECHNIQUE (SQL).",
                    codeSnippet = """-- Parcours complet Merise -> SQL :
-- 1. MCD (Conceptuel) : Entites, Associations, Cardinalites
-- 2. MLD (Logique)    : Tables, Cles Primaires (PK) & Etrangeres (FK)
-- 3. MPD (Physique)   : Script SQL adapte au SGBD (MySQL, PostgreSQL...)

-- Regle d'or : un bon MCD produit automatiquement un SQL sans redondance.""",
                    codeOutput = "MCD (Métier) -> MLD (Relationnel) -> MPD (SQL exécutable)",
                    tip = "Ne commencez jamais par écrire CREATE TABLE : clarifiez d'abord les règles de gestion avec le client."
                ),
                LessonSection(
                    heading = "Le dictionnaire de données",
                    body = "Avant de tracer le MCD, recensez chaque donnée élémentaire unique (pas de synonymes comme « nomClient » et « client_nom », pas de polysèmes, pas de données calculées comme le montant TTC si HT et TVA existent déjà).",
                    codeSnippet = """-- Code          | Signification          | Type      | Regle
-- id_client     | Identifiant client     | INT       | Unique, Auto
-- nom_client    | Nom complet du client  | VARCHAR   | Obligatoire
-- email         | Adresse e-mail         | VARCHAR   | Unique
-- date_cmd      | Date de la commande    | DATE      | Obligatoire
-- qte           | Quantite commandee     | INT       | > 0
-- prix_unit     | Prix unitaire HT       | DECIMAL   | >= 0""",
                    codeOutput = "Dictionnaire épuré : 0 doublon, 0 donnée calculée"
                ),
                LessonSection(
                    heading = "Règles de gestion explicites",
                    body = "Les règles de gestion traduisent le fonctionnement réel de l'entreprise et fixent directement vos cardinalités : « Un client peut passer 0 ou plusieurs commandes ; une commande appartient à un et un seul client ».",
                    codeSnippet = """-- Exemple de regles de gestion (RG) :
-- RG1 : Un client passe 0 a N commandes.
-- RG2 : Une commande est passee par 1 et 1 seul client.
-- RG3 : Une commande contient 1 a N produits.
-- RG4 : Un produit figure dans 0 a N commandes.""",
                    codeOutput = "RG1..RG4 prêtes à être modélisées dans le MCD"
                )
            ),
            keyTakeaways = listOf(
                "3 niveaux : MCD (métier) → MLD (tables & clés) → MPD (SQL)",
                "Éliminez synonymes, polysèmes et données calculées du dictionnaire",
                "Chaque cardinalité du MCD doit découler d'une règle de gestion claire"
            ),
            xpReward = 65
        ),
        LessonContent(
            id = "mer_2",
            languageId = LanguageId.MERISE,
            orderIndex = 2,
            title = "MCD : entités, associations, cardinalités",
            summary = "Maîtriser le cœur de Merise : entités, identifiants, propriétés portées et lecture exacte des cardinalités.",
            durationMinutes = 13,
            sections = listOf(
                LessonSection(
                    heading = "Entités, propriétés et identifiants",
                    body = "Une entité représente un objet concret ou abstrait du domaine (CLIENT, COMMANDE, PRODUIT). Elle possède des propriétés et au moins un identifiant unique (souligné dans le schéma) qui deviendra la clé primaire SQL.",
                    codeSnippet = """-- Notation textuelle d'un MCD :
-- [CLIENT]   : (#id_client, nom, email)
-- [COMMANDE] : (#id_cmd, date_cmd, statut)
-- [PRODUIT]  : (#id_prod, libelle, prix_unit)""",
                    codeOutput = "3 entités autonomes identifiées par #id"
                ),
                LessonSection(
                    heading = "Lire les 4 cardinalités (min, max)",
                    body = "La cardinalité s'écrit toujours côté entité en répondant à : « Pour une occurrence de cette entité, combien de fois participe-t-elle au minimum et au maximum à l'association ? »",
                    codeSnippet = """-- (0,1) : au plus un (optionnel)
-- (1,1) : exactement un (obligatoire)
-- (0,N) : zero ou plusieurs
-- (1,N) : au moins un, potentiellement plusieurs

-- CLIENT ---(0,N)--- (PASSER) ---(1,1)--- COMMANDE
-- COMMANDE -(1,N)--- (CONTENIR: qte) -(0,N)- PRODUIT""",
                    codeOutput = "PASSER = relation 1:N | CONTENIR = relation N:M",
                    tip = "Le piège classique : inversez jamais le côté ! Posez toujours la question à partir de l'entité où vous écrivez la cardinalité."
                ),
                LessonSection(
                    heading = "Propriétés portées par une association",
                    body = "Si une information dépend simultanément de deux entités (comme la quantité commandée d'un produit dans une commande précise), elle appartient à l'association CONTENIR, jamais à COMMANDE ni à PRODUIT.",
                    codeSnippet = """-- Erreur : mettre 'qte' dans PRODUIT (faux !)
-- Correct : porter 'qte' et 'prix_applique' sur (CONTENIR)
--   COMMANDE --(1,N)-- (CONTENIR: qte, prix_applique) --(0,N)-- PRODUIT""",
                    codeOutput = "Historisation du prix et quantité exacte par ligne"
                )
            ),
            keyTakeaways = listOf(
                "Chaque entité doit posséder un identifiant unique stable (#id)",
                "Les 4 couples standards sont (0,1), (1,1), (0,N) et (1,N)",
                "Une donnée dépendant de plusieurs entités est portée par l'association"
            ),
            xpReward = 65
        ),
        LessonContent(
            id = "mer_3",
            languageId = LanguageId.MERISE,
            orderIndex = 3,
            title = "Associations complexes & héritage",
            summary = "Gérer les associations réflexives, ternaires, identifiants relatifs et généralisation/spécialisation.",
            durationMinutes = 12,
            sections = listOf(
                LessonSection(
                    heading = "Association réflexive (auto-association)",
                    body = "Une entité peut être liée à elle-même — par exemple un EMPLOYÉ qui manage d'autres EMPLOYÉS. On indique alors clairement les rôles sur chaque branche.",
                    codeSnippet = """-- EMPLOYE --(0,N, manager)-- (ENCADRER) --(0,1, subordonne)-- EMPLOYE
-- Traduction SQL directe (cle etrangere auto-referente) :
CREATE TABLE employe (
    id_emp INT PRIMARY KEY,
    nom VARCHAR(80) NOT NULL,
    id_manager INT NULL,
    FOREIGN KEY (id_manager) REFERENCES employe(id_emp)
);""",
                    codeOutput = "Hiérarchie d'entreprise modélisée en une seule table"
                ),
                LessonSection(
                    heading = "Entité faible & identifiant relatif",
                    body = "Une entité faible n'a pas de sens sans son entité parente (ex : LIGNE ou CHAMBRE numérotée 101 par HÔTEL). Sa clé primaire combine l'identifiant du parent et son propre numéro.",
                    codeSnippet = """CREATE TABLE chambre (
    id_hotel INT NOT NULL,
    num_chambre INT NOT NULL,
    capacite INT NOT NULL,
    PRIMARY KEY (id_hotel, num_chambre),
    FOREIGN KEY (id_hotel) REFERENCES hotel(id_hotel) ON DELETE CASCADE
);""",
                    codeOutput = "Clé primaire composite (id_hotel, num_chambre)"
                ),
                LessonSection(
                    heading = "Héritage (spécialisation / généralisation)",
                    body = "Lorsqu'un PERSONNE regroupe des attributs communs à CLIENT et FOURNISSEUR, la stratégie la plus propre en SQL est une table mère + des tables filles partageant la même clé primaire/étrangère.",
                    codeSnippet = """CREATE TABLE personne (
    id_personne INT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL
);
CREATE TABLE client (
    id_personne INT PRIMARY KEY,
    points_fidelite INT DEFAULT 0,
    FOREIGN KEY (id_personne) REFERENCES personne(id_personne)
);""",
                    codeOutput = "Zéro colonne NULL inutile, intégrité garantie",
                    tip = "Sur un héritage, utilisez les contraintes (X) exclusion ou (T) totalité dans le MCD pour documenter si un sous-type est obligatoire ou exclusif."
                )
            ),
            keyTakeaways = listOf(
                "Une association réflexive se traduit par une FK pointant vers la même table",
                "L'identifiant relatif produit une clé primaire composite en SQL",
                "Table mère + tables filles évite les colonnes NULL massives en héritage"
            ),
            xpReward = 65
        ),
        LessonContent(
            id = "mer_4",
            languageId = LanguageId.MERISE,
            orderIndex = 4,
            title = "MLD : passage MCD → MLD & Normalisation",
            summary = "Appliquer mécaniquement les règles de transformation en tables relationnelles et valider 1FN, 2FN et 3FN.",
            durationMinutes = 13,
            sections = listOf(
                LessonSection(
                    heading = "Les 3 règles essentielles MCD → MLD",
                    body = "La transformation suit des règles strictes selon les cardinalités maximales :",
                    codeSnippet = """-- R1 (Entite)      : devient une table (PK = identifiant).
-- R2 (Relation 1:N): la PK du cote (0,N)/(1,N) migre en FK cote (0,1)/(1,1).
--   CLIENT(id_client, nom, email)
--   COMMANDE(id_cmd, date_cmd, #id_client)
--
-- R3 (Relation N:M): devient une table d'association !
--   PK = couple des PK des entites + proprietes portees.
--   CONTENIR(#id_cmd, #id_prod, qte, prix_applique)""",
                    codeOutput = "Schéma relationnel complet sans perte d'information"
                ),
                LessonSection(
                    heading = "Les 3 premières formes normales (1FN, 2FN, 3FN)",
                    body = "La normalisation élimine les redondances et anomalies de mise à jour (insertion, suppression, modification).",
                    codeSnippet = """-- 1FN (Atomicite)  : 1 cellule = 1 seule valeur (pas "C, Python").
-- 2FN (Dependance) : en cle composite, tout attribut depend de TOUTE la cle.
--   contenir(id_cmd, id_prod, qte) -> OK (qte depend des 2)
--   libelle depend seulement de id_prod -> reste dans PRODUIT !
-- 3FN (Transitivite): aucun attribut ne depend d'un autre attribut non-cle.
--   client(id_client, code_postal, ville) -> mieux: table VILLE(cp, nom)""",
                    codeOutput = "Base normalisée en 3FN : cohérence garantie",
                    tip = "Moyen mnémotechnique célèbre : « Chaque attribut doit dépendre de la clé (1FN), de toute la clé (2FN) et de rien que la clé (3FN) »."
                )
            ),
            keyTakeaways = listOf(
                "1:N → la clé étrangère va TOUJOURS côté cardinalité max = 1",
                "N:M → création obligatoire d'une table de jointure à PK composite",
                "En 3FN, aucune redondance ni anomalie de modification"
            ),
            xpReward = 70
        ),
        LessonContent(
            id = "mer_5",
            languageId = LanguageId.MERISE,
            orderIndex = 5,
            title = "MPD & SQL DDL : créer les tables",
            summary = "Traduire le MLD en SQL exécutable : types adaptés, clés, contraintes d'intégrité, cascades et index.",
            durationMinutes = 13,
            sections = listOf(
                LessonSection(
                    heading = "CREATE TABLE avec contraintes complètes",
                    body = "Le MPD ajoute les types SQL précis, les contraintes NOT NULL, UNIQUE, CHECK, DEFAULT et l'intégrité référentielle FOREIGN KEY.",
                    codeSnippet = """CREATE TABLE client (
    id_client INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE
);

CREATE TABLE commande (
    id_cmd INT PRIMARY KEY AUTO_INCREMENT,
    date_cmd DATE NOT NULL DEFAULT (CURRENT_DATE),
    id_client INT NOT NULL,
    CONSTRAINT fk_cmd_client
        FOREIGN KEY (id_client) REFERENCES client(id_client)
        ON DELETE RESTRICT
);""",
                    codeOutput = "Tables client et commande créées avec intégrité référentielle"
                ),
                LessonSection(
                    heading = "Table d'association N:M et indexation",
                    body = "Utilisez CHECK pour garantir les règles métier directement dans le SGBD et INDEX sur les clés étrangères fréquemment jointes.",
                    codeSnippet = """CREATE TABLE contenir (
    id_cmd INT NOT NULL,
    id_prod INT NOT NULL,
    qte INT NOT NULL CHECK (qte > 0),
    prix_applique DECIMAL(10, 2) NOT NULL CHECK (prix_applique >= 0),
    PRIMARY KEY (id_cmd, id_prod),
    FOREIGN KEY (id_cmd) REFERENCES commande(id_cmd) ON DELETE CASCADE,
    FOREIGN KEY (id_prod) REFERENCES produit(id_prod)
);

CREATE INDEX idx_cmd_client ON commande(id_client);""",
                    codeOutput = "Index idx_cmd_client créé : jointures accélérées",
                    tip = "ON DELETE CASCADE supprime les lignes enfants si la commande est supprimée ; ON DELETE RESTRICT interdit la suppression d'un client qui a déjà commandé."
                )
            ),
            keyTakeaways = listOf(
                "Créez toujours les tables mères avant les tables contenant des FOREIGN KEY",
                "CHECK (qte > 0) protège vos données même hors de l'application",
                "Indexez les colonnes de clés étrangères et de recherche fréquente"
            ),
            xpReward = 70
        ),
        LessonContent(
            id = "mer_6",
            languageId = LanguageId.MERISE,
            orderIndex = 6,
            title = "SQL avancé : JOIN, agrégats, transactions",
            summary = "Exploiter votre modèle Merise avec jointures, GROUP BY/HAVING, sous-requêtes, vues et transactions ACID.",
            durationMinutes = 14,
            sections = listOf(
                LessonSection(
                    heading = "Jointures INNER JOIN et LEFT JOIN",
                    body = "INNER JOIN ne renvoie que les lignes ayant une correspondance dans les deux tables. LEFT JOIN conserve toutes les lignes de la table de gauche (utile pour repérer les clients sans commande).",
                    codeSnippet = """SELECT c.nom, COUNT(cmd.id_cmd) AS nb_commandes
FROM client c
LEFT JOIN commande cmd ON cmd.id_client = c.id_client
GROUP BY c.id_client, c.nom
HAVING COUNT(cmd.id_cmd) >= 0
ORDER BY nb_commandes DESC;""",
                    codeOutput = "nom   | nb_commandes\nLina  | 4\nAlex  | 2\nHugo  | 0"
                ),
                LessonSection(
                    heading = "Chiffre d'affaires & Vues SQL",
                    body = "WHERE filtre les lignes AVANT le regroupement ; HAVING filtre les groupes APRÈS agrégation. Une VIEW enregistre une requête complexe réutilisable comme une table virtuelle.",
                    codeSnippet = """CREATE VIEW v_ca_par_client AS
SELECT c.nom, SUM(co.qte * co.prix_applique) AS total_ht
FROM client c
INNER JOIN commande cmd ON cmd.id_client = c.id_client
INNER JOIN contenir co ON co.id_cmd = cmd.id_cmd
GROUP BY c.id_client, c.nom
HAVING SUM(co.qte * co.prix_applique) > 100;""",
                    codeOutput = "Vue v_ca_par_client créée"
                ),
                LessonSection(
                    heading = "Transactions ACID (BEGIN / COMMIT / ROLLBACK)",
                    body = "Une transaction regroupe plusieurs opérations indivisibles : soit tout réussit (COMMIT), soit tout est annulé (ROLLBACK) en cas d'erreur.",
                    codeSnippet = """BEGIN;
INSERT INTO commande (id_client, date_cmd) VALUES (1, CURRENT_DATE);
INSERT INTO contenir (id_cmd, id_prod, qte, prix_applique) VALUES (10, 3, 2, 19.90);
UPDATE produit SET stock = stock - 2 WHERE id_prod = 3 AND stock >= 2;
COMMIT;""",
                    codeOutput = "Transaction validée de façon atomique",
                    tip = "En cas d'erreur de stock ou de contrainte, exécutez ROLLBACK; pour restaurer instantanément l'état cohérent précédent."
                )
            ),
            keyTakeaways = listOf(
                "LEFT JOIN + IS NULL trouve facilement les enregistrements orphelins",
                "WHERE filtre avant GROUP BY ; HAVING filtre après agrégation",
                "Encadrez toute écriture multi-tables dans BEGIN ... COMMIT / ROLLBACK"
            ),
            xpReward = 75
        )
    )

    val exercises: List<ExerciseItem> = listOf(
        ExerciseItem(
            id = "mer_ex_1",
            languageId = LanguageId.MERISE,
            lessonId = "mer_5",
            orderIndex = 1,
            title = "Déclarer une clé étrangère",
            difficulty = "Facile",
            prompt = "Complétez la contrainte SQL pour lier id_client à la clé primaire de la table client.",
            contextCodeBefore = "CREATE TABLE commande (\n    id_cmd INT PRIMARY KEY,\n    id_client INT NOT NULL,\n    ",
            contextCodeAfter = "\n);",
            starterInput = "FOREIGN KEY (id_client) ",
            blankPlaceholder = "FOREIGN KEY (id_client) REFERENCES client(id_client)",
            hint = "Utilisez le mot-clé REFERENCES suivi de table(colonne).",
            acceptedAnswers = listOf(
                "FOREIGN KEY (id_client) REFERENCES client(id_client)",
                "FOREIGN KEY (id_client) REFERENCES client (id_client)"
            ),
            solutionCode = "FOREIGN KEY (id_client) REFERENCES client(id_client)",
            expectedOutput = "Intégrité référentielle 1:N garantie",
            explanation = "En Merise, la relation 1:N place la clé étrangère côté (1,1) et référence la clé primaire du côté (0,N)."
        ),
        ExerciseItem(
            id = "mer_ex_2",
            languageId = LanguageId.MERISE,
            lessonId = "mer_5",
            orderIndex = 2,
            title = "Clé primaire composite N:M",
            difficulty = "Facile",
            prompt = "Déclarez la clé primaire composite de la table d'association contenir sur (id_cmd, id_prod).",
            contextCodeBefore = "CREATE TABLE contenir (\n    id_cmd INT NOT NULL,\n    id_prod INT NOT NULL,\n    qte INT NOT NULL,\n    ",
            contextCodeAfter = "\n);",
            starterInput = "PRIMARY KEY ()",
            blankPlaceholder = "PRIMARY KEY (id_cmd, id_prod)",
            hint = "Listez les deux colonnes séparées par une virgule entre parenthèses.",
            acceptedAnswers = listOf(
                "PRIMARY KEY (id_cmd, id_prod)",
                "PRIMARY KEY (id_prod, id_cmd)"
            ),
            solutionCode = "PRIMARY KEY (id_cmd, id_prod)",
            expectedOutput = "Un produit ne peut apparaître qu'une fois par commande",
            explanation = "Une relation N:M devient en MLD une table dont la PK est formée des PK des deux entités liées."
        ),
        ExerciseItem(
            id = "mer_ex_3",
            languageId = LanguageId.MERISE,
            lessonId = "mer_6",
            orderIndex = 3,
            title = "Jointure externe LEFT JOIN",
            difficulty = "Moyen",
            prompt = "Écrivez la jointure pour afficher tous les clients même ceux n'ayant passé aucune commande.",
            contextCodeBefore = "SELECT c.nom, cmd.id_cmd\nFROM client c\n",
            contextCodeAfter = ";",
            starterInput = "LEFT JOIN commande cmd ",
            blankPlaceholder = "LEFT JOIN commande cmd ON cmd.id_client = c.id_client",
            hint = "Précisez la condition ON cmd.id_client = c.id_client.",
            acceptedAnswers = listOf(
                "LEFT JOIN commande cmd ON cmd.id_client = c.id_client",
                "LEFT JOIN commande cmd ON c.id_client = cmd.id_client"
            ),
            solutionCode = "LEFT JOIN commande cmd ON cmd.id_client = c.id_client",
            expectedOutput = "Tous les clients listés (NULL si 0 commande)",
            explanation = "LEFT JOIN préserve toutes les lignes de la table client à gauche même sans correspondance."
        ),
        ExerciseItem(
            id = "mer_ex_4",
            languageId = LanguageId.MERISE,
            lessonId = "mer_6",
            orderIndex = 4,
            title = "Filtrer un regroupement avec HAVING",
            difficulty = "Moyen",
            prompt = "Ne conservez que les clients ayant passé strictement plus de 2 commandes.",
            contextCodeBefore = "SELECT id_client, COUNT(*) AS nb\nFROM commande\nGROUP BY id_client\n",
            contextCodeAfter = ";",
            starterInput = "HAVING ",
            blankPlaceholder = "HAVING COUNT(*) > 2",
            hint = "Utilisez HAVING suivi de COUNT(*) > 2.",
            acceptedAnswers = listOf(
                "HAVING COUNT(*) > 2",
                "HAVING nb > 2",
                "HAVING COUNT(*) >= 3"
            ),
            solutionCode = "HAVING COUNT(*) > 2",
            expectedOutput = "Clients avec 3 commandes ou plus",
            explanation = "WHERE ne peut pas filtrer un agrégat COUNT(*) ; il faut utiliser HAVING après GROUP BY."
        ),
        ExerciseItem(
            id = "mer_ex_5",
            languageId = LanguageId.MERISE,
            lessonId = "mer_6",
            orderIndex = 5,
            title = "Valider une transaction SQL",
            difficulty = "Avancé",
            prompt = "Terminez la transaction pour enregistrer définitivement les deux modifications.",
            contextCodeBefore = "BEGIN;\nUPDATE compte SET solde = solde - 100 WHERE id = 1;\nUPDATE compte SET solde = solde + 100 WHERE id = 2;\n",
            contextCodeAfter = "",
            starterInput = "",
            blankPlaceholder = "COMMIT;",
            hint = "Le mot-clé SQL qui valide une transaction est COMMIT;",
            acceptedAnswers = listOf("COMMIT;", "COMMIT", "commit;", "commit"),
            solutionCode = "COMMIT;",
            expectedOutput = "Virement appliqué de façon atomique",
            explanation = "COMMIT rend persistantes toutes les opérations exécutées depuis BEGIN."
        )
    )

    val quizzes: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "mer_q_1",
            languageId = LanguageId.MERISE,
            prompt = "Dans quel ordre enchaîne-t-on les 3 modèles Merise ?",
            options = listOf("MLD → MCD → MPD", "MCD → MLD → MPD", "MPD → MLD → MCD", "MCD → MPD → MLD"),
            correctIndex = 1,
            explanation = "On part du métier (MCD), puis on traduit en relationnel (MLD), et enfin en SQL technique (MPD)."
        ),
        QuizQuestion(
            id = "mer_q_2",
            languageId = LanguageId.MERISE,
            prompt = "Où place-t-on la clé étrangère pour une association CLIENT (0,N) — (1,1) COMMANDE ?",
            options = listOf("Dans CLIENT", "Dans COMMANDE", "Dans une nouvelle table", "Nulle part"),
            correctIndex = 1,
            explanation = "Pour une relation 1:N, la PK du côté N migre en clé étrangère du côté de cardinalité max = 1 (COMMANDE)."
        ),
        QuizQuestion(
            id = "mer_q_3",
            languageId = LanguageId.MERISE,
            prompt = "Que devient une association N:M lors du passage du MCD au MLD ?",
            options = listOf("Une simple colonne", "Une table d'association à clé primaire composite", "Un index", "Une vue SQL"),
            correctIndex = 1,
            explanation = "Une relation plusieurs-à-plusieurs exige une table intermédiaire contenant les PK des deux entités."
        ),
        QuizQuestion(
            id = "mer_q_4",
            languageId = LanguageId.MERISE,
            prompt = "Quelle règle impose la 1re forme normale (1FN) ?",
            options = listOf("Des attributs atomiques (1 valeur par cellule)", "Aucune clé étrangère", "Exactement 3 tables", "Pas d'index"),
            correctIndex = 0,
            explanation = "La 1FN interdit les listes ou groupes répétitifs dans une même colonne."
        ),
        QuizQuestion(
            id = "mer_q_5",
            languageId = LanguageId.MERISE,
            prompt = "Dans quelle table place-t-on la propriété « quantité » d'une commande ?",
            options = listOf("PRODUIT", "COMMANDE", "L'association CONTENIR", "CLIENT"),
            correctIndex = 2,
            explanation = "La quantité dépend à la fois de la commande et du produit : elle est portée par CONTENIR."
        ),
        QuizQuestion(
            id = "mer_q_6",
            languageId = LanguageId.MERISE,
            prompt = "Quelle clause SQL filtre les groupes après un GROUP BY ?",
            options = listOf("WHERE", "HAVING", "ORDER BY", "CHECK"),
            correctIndex = 1,
            explanation = "WHERE s'applique avant le regroupement ; HAVING s'applique sur les résultats agrégés."
        ),
        QuizQuestion(
            id = "mer_q_7",
            languageId = LanguageId.MERISE,
            prompt = "Quelle jointure conserve tous les clients même sans commande associée ?",
            options = listOf("INNER JOIN", "CROSS JOIN", "LEFT JOIN", "SELF JOIN"),
            correctIndex = 2,
            explanation = "LEFT JOIN retourne toutes les lignes de la table de gauche et met NULL si aucune commande n'existe."
        ),
        QuizQuestion(
            id = "mer_q_8",
            languageId = LanguageId.MERISE,
            prompt = "Quelle commande annule les modifications d'une transaction SQL en cours ?",
            options = listOf("DELETE;", "DROP;", "ROLLBACK;", "COMMIT;"),
            correctIndex = 2,
            explanation = "ROLLBACK restaure la base dans l'état cohérent antérieur au BEGIN."
        )
    )
}
