package com.example.data

object CurriculumPhp {
    val lessons: List<LessonContent> = listOf(
        LessonContent(
            id = "php_1",
            languageId = LanguageId.PHP,
            orderIndex = 1,
            title = "Syntaxe PHP 8, variables \$ et chaînes",
            summary = "Exécuter un script côté serveur, typer strictement et maîtriser l'interpolation et la concaténation.",
            durationMinutes = 10,
            sections = listOf(
                LessonSection(
                    heading = "Base d'un fichier PHP moderne",
                    body = "Un script PHP commence par <?php. La directive declare(strict_types=1); force le respect rigoureux des types. Toutes les variables commencent par \$, et l'opérateur point (.) concatène deux chaînes.",
                    codeSnippet = "<?php\ndeclare(strict_types=1);\n\n\$nom = \"Nadia\";\n\$niveau = 4;\n\$actif = true;\n\necho \"Bienvenue \" . \$nom . \" (niv. \$niveau)\\n\";\necho \"Actif: \" . (\$actif ? \"oui\" : \"non\");",
                    codeOutput = "Bienvenue Nadia (niv. 4)\nActif: oui",
                    tip = "Les guillemets doubles interprètent les variables comme \$nom ; les guillemets simples sont plus rapides et affichent le texte brut."
                ),
                LessonSection(
                    heading = "Comparaison stricte et typage",
                    body = "Comme en JavaScript, == effectue des conversions implicites dangereuses (0 == \"abc\" en ancien PHP). Privilégiez toujours === et !== pour vérifier à la fois la valeur et le type.",
                    codeSnippet = "<?php\n\$a = \"10\";\n\$b = 10;\nvar_dump(\$a == \$b);  // bool(true)\nvar_dump(\$a === \$b); // bool(false)",
                    codeOutput = "bool(true)\nbool(false)"
                ),
                LessonSection(
                    heading = "Fonctions texte pratiques (PHP 8)",
                    body = "PHP 8 propose str_contains(), str_starts_with() et str_ends_with(), bien plus lisibles que strpos() !== false.",
                    codeSnippet = "<?php\n\$url = \"https://codesprint.local/php\";\nif (str_starts_with(\$url, \"https://\") && str_contains(\$url, \"php\")) {\n    echo \"URL PHP securisee\";\n}",
                    codeOutput = "URL PHP securisee"
                )
            ),
            keyTakeaways = listOf(
                "Activez declare(strict_types=1); en haut de vos fichiers PHP",
                "Le point (.) concatène ; === compare valeur ET type",
                "str_contains / str_starts_with simplifient l'analyse de texte"
            ),
            xpReward = 60
        ),
        LessonContent(
            id = "php_2",
            languageId = LanguageId.PHP,
            orderIndex = 2,
            title = "Conditions, match(), ?? et boucles",
            summary = "Contrôler le flux avec les opérateurs modernes de PHP 8 et éviter les avertissements Undefined.",
            durationMinutes = 11,
            sections = listOf(
                LessonSection(
                    heading = "Coalescence nulle (??) et vaisseau (<=>)",
                    body = "?? renvoie la première valeur non nulle sans déclencher d'avertissement si la clé est absente. L'opérateur spaceship <=> renvoie -1, 0 ou 1, idéal pour les tris.",
                    codeSnippet = "<?php\n\$pseudo = \$_GET['user'] ?? 'Invité';\necho \"Bonjour \$pseudo\\n\";\n\necho (5 <=> 10) . \" \" . (10 <=> 10) . \" \" . (15 <=> 10);",
                    codeOutput = "Bonjour Invité\n-1 0 1"
                ),
                LessonSection(
                    heading = "Expression match() (PHP 8)",
                    body = "Contrairement à switch, match() retourne directement une valeur, utilise la comparaison stricte === et n'a pas besoin de break.",
                    codeSnippet = "<?php\n\$code = 404;\n\$message = match (\$code) {\n    200, 201 => \"Succes\",\n    401, 403 => \"Acces refuse\",\n    404      => \"Ressource introuvable\",\n    default  => \"Erreur serveur\"\n};\necho \$message;",
                    codeOutput = "Ressource introuvable",
                    tip = "Si aucun cas ne correspond et qu'il n'y a pas de default, match() lève une exception UnhandledMatchError : c'est une sécurité contre les oublis."
                ),
                LessonSection(
                    heading = "Boucles for, while et foreach",
                    body = "Utilisez for pour un compteur numérique, while pour une condition dynamique et foreach pour parcourir tableaux ou objets.",
                    codeSnippet = "<?php\n\$somme = 0;\nfor (\$i = 1; \$i <= 5; \$i++) {\n    \$somme += \$i;\n}\necho \"Somme = \$somme\";",
                    codeOutput = "Somme = 15"
                )
            ),
            keyTakeaways = listOf(
                "\$x ?? 'defaut' remplace isset(\$x) ? \$x : 'defaut'",
                "match() fait du === strict et retourne une expression",
                "Ajoutez toujours une branche default dans match()"
            ),
            xpReward = 60
        ),
        LessonContent(
            id = "php_3",
            languageId = LanguageId.PHP,
            orderIndex = 3,
            title = "Tableaux associatifs et transformations",
            summary = "Maîtriser les tableaux PHP, foreach, array_map, array_filter et array_reduce.",
            durationMinutes = 12,
            sections = listOf(
                LessonSection(
                    heading = "Listes et tableaux associatifs",
                    body = "Un tableau PHP peut servir à la fois de liste indexée et de dictionnaire clé-valeur avec la double flèche =>.",
                    codeSnippet = "<?php\n\$versions = [\n    \"php\" => 8.3,\n    \"python\" => 3.12,\n    \"java\" => 21\n];\nforeach (\$versions as \$lang => \$ver) {\n    echo strtoupper(\$lang) . \": \$ver\\n\";\n}",
                    codeOutput = "PHP: 8.3\nPYTHON: 3.12\nJAVA: 21"
                ),
                LessonSection(
                    heading = "array_filter, array_map et array_reduce",
                    body = "Associées aux fonctions fléchées fn(\$x) => ..., ces fonctions rendent le traitement des collections clair et déclaratif.",
                    codeSnippet = "<?php\n\$notes = [8, 14, 17, 6, 19];\n\$valides = array_filter(\$notes, fn(\$n) => \$n >= 10);\n\$sur100 = array_map(fn(\$n) => \$n * 5, \$valides);\n\$total = array_reduce(\$sur100, fn(\$acc, \$v) => \$acc + \$v, 0);\n\necho \"Nb: \" . count(\$valides) . \" | Total: \$total\";",
                    codeOutput = "Nb: 3 | Total: 250"
                ),
                LessonSection(
                    heading = "Déstructuration et opérateur spread (...)",
                    body = "Fusionnez plusieurs tableaux ou extrayez directement leurs valeurs sans code superflu.",
                    codeSnippet = "<?php\n\$base = [\"C\", \"PHP\"];\n\$tous = [...\$base, \"Python\", \"JS\"];\n[\$premier, \$deuxieme] = \$tous;\necho \"\$premier & \$deuxieme (\" . count(\$tous) . \")\";",
                    codeOutput = "C & PHP (4)",
                    tip = "array_filter() conserve les clés d'origine. Passez son résultat dans array_values() si vous avez besoin d'indices réindexés 0, 1, 2 pour du JSON."
                )
            ),
            keyTakeaways = listOf(
                "=> associe une clé à sa valeur dans un tableau",
                "array_values() réindexe proprement après un array_filter()",
                "fn(\$x) => ... capture automatiquement les variables du scope parent"
            ),
            xpReward = 65
        ),
        LessonContent(
            id = "php_4",
            languageId = LanguageId.PHP,
            orderIndex = 4,
            title = "Fonctions typées et organisation",
            summary = "Écrire des signatures strictes, des paramètres nommés, des types union et des inclusions propres.",
            durationMinutes = 11,
            sections = listOf(
                LessonSection(
                    heading = "Paramètres typés, nullables et nommés",
                    body = "PHP 8 autorise les types union (int|float), nullables (?string) et les arguments nommés pour clarifier les appels.",
                    codeSnippet = "<?php\nfunction calculerPrix(float \$ht, float \$tva = 0.2, ?string \$devise = 'EUR'): string {\n    \$ttc = round(\$ht * (1 + \$tva), 2);\n    return \$devise ? \"\$ttc \$devise\" : (string)\$ttc;\n}\n\necho calculerPrix(ht: 100.0, devise: 'USD');",
                    codeOutput = "120 USD"
                ),
                LessonSection(
                    heading = "Organisation en fichiers (require_once)",
                    body = "Découpez votre application en modules. require_once stoppe le script avec une erreur fatale si un fichier vital manque et garantit qu'il n'est chargé qu'une seule fois.",
                    codeSnippet = "<?php\nrequire_once __DIR__ . '/config.php';\nrequire_once __DIR__ . '/helpers.php';\n\necho \"Application initialisee\";",
                    codeOutput = "Application initialisee",
                    tip = "Préfixez toujours vos chemins par __DIR__ pour éviter les bugs de répertoire courant."
                )
            ),
            keyTakeaways = listOf(
                "Précisez toujours le type des paramètres et du retour (: string, : void, : float)",
                "Les arguments nommés (tva: 0.1) rendent les appels auto-documentés",
                "Utilisez require_once __DIR__ . '/...' pour inclure vos dépendances"
            ),
            xpReward = 60
        ),
        LessonContent(
            id = "php_5",
            languageId = LanguageId.PHP,
            orderIndex = 5,
            title = "Formulaires, sessions et API JSON",
            summary = "Gérer les superglobales \$_GET/\$_POST, les sessions utilisateurs et renvoyer des réponses REST JSON.",
            durationMinutes = 12,
            sections = listOf(
                LessonSection(
                    heading = "Valider une requête POST",
                    body = "Ne faites jamais confiance aux données envoyées par le client. Nettoyez et validez chaque champ avant de l'utiliser.",
                    codeSnippet = "<?php\n\$email = filter_var(trim(\$_POST['email'] ?? ''), FILTER_VALIDATE_EMAIL);\nif (!\$email) {\n    http_response_code(400);\n    echo \"Email invalide\";\n} else {\n    echo \"Email valide : \" . htmlspecialchars(\$email, ENT_QUOTES, 'UTF-8');\n}",
                    codeOutput = "Email valide : dev@exemple.com"
                ),
                LessonSection(
                    heading = "Créer un endpoint JSON propre",
                    body = "Définissez l'en-tête Content-Type: application/json et utilisez json_encode() avec JSON_UNESCAPED_UNICODE pour préserver les accents.",
                    codeSnippet = "<?php\nheader('Content-Type: application/json; charset=utf-8');\n\$reponse = [\n    'statut' => 'ok',\n    'cours' => ['C', 'Python', 'PHP', 'Java', 'JS']\n];\necho json_encode(\$reponse, JSON_UNESCAPED_UNICODE);",
                    codeOutput = "{\"statut\":\"ok\",\"cours\":[\"C\",\"Python\",\"PHP\",\"Java\",\"JS\"]}",
                    tip = "Pour lire un corps JSON envoyé en POST (API REST), utilisez json_decode(file_get_contents('php://input'), true)."
                ),
                LessonSection(
                    heading = "Sessions côté serveur",
                    body = "session_start() initialise un identifiant de session sécurisé permettant de conserver des données entre plusieurs pages.",
                    codeSnippet = "<?php\nsession_start();\n\$_SESSION['user_id'] = 42;\nsession_regenerate_id(true); // Anti fixation de session",
                    codeOutput = "Session active (user_id=42)"
                )
            ),
            keyTakeaways = listOf(
                "Validez systématiquement \$_GET et \$_POST avec filter_var()",
                "Envoyez header('Content-Type: application/json') avant json_encode()",
                "Appelez session_regenerate_id(true) juste après une connexion réussie"
            ),
            xpReward = 70
        ),
        LessonContent(
            id = "php_6",
            languageId = LanguageId.PHP,
            orderIndex = 6,
            title = "POO PHP 8, PDO et sécurité web",
            summary = "Maîtriser classes, interfaces, requêtes préparées PDO, hachage de mots de passe et protection XSS/SQL.",
            durationMinutes = 14,
            sections = listOf(
                LessonSection(
                    heading = "Promotion de constructeur et readonly",
                    body = "PHP 8 permet de déclarer, typer et affecter les propriétés directement dans __construct(). readonly empêche toute modification ultérieure.",
                    codeSnippet = "<?php\nclass Utilisateur {\n    public function __construct(\n        public readonly string \$nom,\n        private int \$xp = 0\n    ) {}\n\n    public function gagnerXp(int \$points): void {\n        \$this->xp += max(0, \$points);\n    }\n\n    public function getXp(): int {\n        return \$this->xp;\n    }\n}\n\$u = new Utilisateur(\"Téo\", 150);\n\$u->gagnerXp(50);\necho \"\$u->nom: \" . \$u->getXp() . \" XP\";",
                    codeOutput = "Téo: 200 XP"
                ),
                LessonSection(
                    heading = "Requêtes préparées avec PDO (anti SQLi)",
                    body = "Ne concaténez jamais une variable utilisateur dans une requête SQL ! Les requêtes préparées séparent la structure SQL des données.",
                    codeSnippet = "<?php\n// \$pdo = new PDO(\$dsn, \$user, \$pass, [PDO::ATTR_ERRMODE => PDO::ERRMODE_EXCEPTION]);\n\$stmt = \$pdo->prepare('SELECT id, nom FROM users WHERE email = :email');\n\$stmt->execute(['email' => \$email]);\n\$user = \$stmt->fetch(PDO::FETCH_ASSOC);",
                    codeOutput = "Requête SQL protégée contre les injections",
                    tip = "Pour les mots de passe, utilisez exclusivement password_hash(\$mdp, PASSWORD_DEFAULT) et password_verify(\$mdp, \$hash) — jamais MD5 ni SHA1."
                ),
                LessonSection(
                    heading = "Protection XSS systématique",
                    body = "Échappez toujours toute donnée dynamique avant de l'injecter dans du HTML avec htmlspecialchars().",
                    codeSnippet = "<?php\n\$saisie = \"<script>alert('xss')</script>\";\necho htmlspecialchars(\$saisie, ENT_QUOTES, 'UTF-8');",
                    codeOutput = "&lt;script&gt;alert(&#039;xss&#039;)&lt;/script&gt;"
                )
            ),
            keyTakeaways = listOf(
                "readonly rend les propriétés immuables après construction",
                "PDO->prepare() + execute() bloque 100% des injections SQL classiques",
                "Utilisez password_hash() / password_verify() et htmlspecialchars()"
            ),
            xpReward = 75
        )
    )

    val exercises: List<ExerciseItem> = listOf(
        ExerciseItem(
            id = "php_ex_1",
            languageId = LanguageId.PHP,
            lessonId = "php_1",
            orderIndex = 1,
            title = "Concaténer deux variables",
            difficulty = "Facile",
            prompt = "Affichez le prénom et le nom séparés par un espace à l'aide de l'opérateur de concaténation PHP.",
            contextCodeBefore = "<?php\n\$prenom = \"Sara\";\n\$nom = \"Ben\";\n",
            contextCodeAfter = "",
            starterInput = "echo \$prenom + \" \" + \$nom;",
            blankPlaceholder = "echo \$prenom . \" \" . \$nom;",
            hint = "En PHP, on utilise le point (.) et non le plus (+) pour concaténer des chaînes.",
            acceptedAnswers = listOf(
                "echo \$prenom . \" \" . \$nom;",
                "echo \$prenom . ' ' . \$nom;",
                "echo \"\$prenom \$nom\";"
            ),
            solutionCode = "echo \$prenom . \" \" . \$nom;",
            expectedOutput = "Sara Ben",
            explanation = "Le point (.) est l'opérateur de concaténation en PHP ; + est réservé à l'addition numérique."
        ),
        ExerciseItem(
            id = "php_ex_2",
            languageId = LanguageId.PHP,
            lessonId = "php_2",
            orderIndex = 2,
            title = "Valeur par défaut avec ??",
            difficulty = "Facile",
            prompt = "Assignez à \$role la valeur de \$data['role'] ou 'membre' si elle n'existe pas.",
            contextCodeBefore = "<?php\n\$data = [];\n",
            contextCodeAfter = "\necho \$role;",
            starterInput = "\$role = \$data['role'];",
            blankPlaceholder = "\$role = \$data['role'] ?? 'membre';",
            hint = "Utilisez l'opérateur de coalescence nulle ??",
            acceptedAnswers = listOf(
                "\$role = \$data['role'] ?? 'membre';",
                "\$role = \$data['role'] ?? \"membre\";",
                "\$role = \$data[\"role\"] ?? \"membre\";"
            ),
            solutionCode = "\$role = \$data['role'] ?? 'membre';",
            expectedOutput = "membre",
            explanation = "L'opérateur ?? renvoie la valeur de droite sans avertissement si la clé est absente ou null."
        ),
        ExerciseItem(
            id = "php_ex_3",
            languageId = LanguageId.PHP,
            lessonId = "php_3",
            orderIndex = 3,
            title = "Filtrer un tableau avec fn()",
            difficulty = "Moyen",
            prompt = "Complétez array_filter pour conserver uniquement les notes >= 10.",
            contextCodeBefore = "\$notes = [8, 12, 16, 7];\n\$valides = ",
            contextCodeAfter = ";",
            starterInput = "array_filter(\$notes, fn(\$n) => )",
            blankPlaceholder = "array_filter(\$notes, fn(\$n) => \$n >= 10)",
            hint = "Écrivez la condition \$n >= 10 après la flèche =>.",
            acceptedAnswers = listOf(
                "array_filter(\$notes, fn(\$n) => \$n >= 10)",
                "array_filter(\$notes, fn(\$n) => \$n > 9)"
            ),
            solutionCode = "array_filter(\$notes, fn(\$n) => \$n >= 10)",
            expectedOutput = "[12, 16]",
            explanation = "La fonction fléchée fn(\$n) => \$n >= 10 garde chaque élément supérieur ou égal à 10."
        ),
        ExerciseItem(
            id = "php_ex_4",
            languageId = LanguageId.PHP,
            lessonId = "php_6",
            orderIndex = 4,
            title = "Appeler une méthode d'objet",
            difficulty = "Moyen",
            prompt = "Affichez le résultat de la méthode getNom() appelée sur l'objet \$user.",
            contextCodeBefore = "<?php\n\$user = new Utilisateur(\"Hugo\");\n",
            contextCodeAfter = "",
            starterInput = "echo \$user.getNom();",
            blankPlaceholder = "echo \$user->getNom();",
            hint = "En PHP, l'accès aux méthodes d'un objet utilise -> et non un point.",
            acceptedAnswers = listOf("echo \$user->getNom();"),
            solutionCode = "echo \$user->getNom();",
            expectedOutput = "Hugo",
            explanation = "La flèche -> est l'opérateur d'accès objet en PHP."
        ),
        ExerciseItem(
            id = "php_ex_5",
            languageId = LanguageId.PHP,
            lessonId = "php_6",
            orderIndex = 5,
            title = "Échapper une sortie HTML (XSS)",
            difficulty = "Avancé",
            prompt = "Utilisez la fonction PHP dédiée pour échapper la variable \$saisie en UTF-8.",
            contextCodeBefore = "<?php\n\$saisie = \"<b>Hi</b>\";\n",
            contextCodeAfter = "",
            starterInput = "echo \$saisie;",
            blankPlaceholder = "echo htmlspecialchars(\$saisie, ENT_QUOTES, 'UTF-8');",
            hint = "Utilisez htmlspecialchars(\$saisie, ENT_QUOTES, 'UTF-8');",
            acceptedAnswers = listOf(
                "echo htmlspecialchars(\$saisie, ENT_QUOTES, 'UTF-8');",
                "echo htmlspecialchars(\$saisie);",
                "echo htmlspecialchars(\$saisie, ENT_QUOTES, \"UTF-8\");"
            ),
            solutionCode = "echo htmlspecialchars(\$saisie, ENT_QUOTES, 'UTF-8');",
            expectedOutput = "&lt;b&gt;Hi&lt;/b&gt;",
            explanation = "htmlspecialchars neutralise les balises HTML et script injectées par un utilisateur."
        )
    )

    val quizzes: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "php_q_1",
            languageId = LanguageId.PHP,
            prompt = "Quel opérateur concatène deux chaînes de caractères en PHP ?",
            options = listOf("+", ".", "&", "::"),
            correctIndex = 1,
            explanation = "Le point (.) assemble deux chaînes. Utiliser + tente une addition arithmétique."
        ),
        QuizQuestion(
            id = "php_q_2",
            languageId = LanguageId.PHP,
            prompt = "Quelle syntaxe crée une entrée clé-valeur dans un tableau associatif ?",
            options = listOf("\"cle\" -> \"val\"", "\"cle\": \"val\"", "\"cle\" => \"val\"", "\"cle\" = \"val\""),
            correctIndex = 2,
            explanation = "La double flèche => lie une clé à sa valeur dans un tableau PHP."
        ),
        QuizQuestion(
            id = "php_q_3",
            languageId = LanguageId.PHP,
            prompt = "Quelle fonction protège contre les failles XSS lors d'un affichage HTML ?",
            options = listOf("md5()", "htmlspecialchars()", "count()", "json_encode()"),
            correctIndex = 1,
            explanation = "htmlspecialchars() convertit les balises <, > et guillemets en entités HTML inoffensives."
        ),
        QuizQuestion(
            id = "php_q_4",
            languageId = LanguageId.PHP,
            prompt = "Que retourne \$a ?? 'defaut' si \$a vaut null ?",
            options = listOf("null", "false", "'defaut'", "Erreur fatale"),
            correctIndex = 2,
            explanation = "L'opérateur ?? renvoie l'opérande droit dès que l'opérande gauche est null ou non défini."
        ),
        QuizQuestion(
            id = "php_q_5",
            languageId = LanguageId.PHP,
            prompt = "Comment appelle-t-on la méthode run() sur l'instance \$app ?",
            options = listOf("\$app.run()", "\$app->run()", "\$app::run()", "app.run()"),
            correctIndex = 1,
            explanation = "-> s'utilise sur une instance ; :: sert aux méthodes statiques et constantes de classe."
        ),
        QuizQuestion(
            id = "php_q_6",
            languageId = LanguageId.PHP,
            prompt = "Quelle est la principale différence entre match() et switch ?",
            options = listOf("match() est plus lent", "match() compare strictement (===) et retourne une valeur", "match() nécessite break", "match() n'accepte que des int"),
            correctIndex = 1,
            explanation = "match() effectue des comparaisons strictes, n'exige pas break et s'utilise comme une expression."
        ),
        QuizQuestion(
            id = "php_q_7",
            languageId = LanguageId.PHP,
            prompt = "Quelle fonction permet de hacher un mot de passe de façon sécurisée ?",
            options = listOf("md5()", "sha1()", "password_hash()", "base64_encode()"),
            correctIndex = 2,
            explanation = "password_hash(\$mdp, PASSWORD_DEFAULT) utilise bcrypt/argon2 avec sel automatique."
        ),
        QuizQuestion(
            id = "php_q_8",
            languageId = LanguageId.PHP,
            prompt = "Quel mécanisme PDO protège contre les injections SQL ?",
            options = listOf("trim()", "Les requêtes préparées", "urlencode()", "session_start()"),
            correctIndex = 1,
            explanation = "prepare() + execute() envoie les paramètres séparément de la requête SQL."
        )
    )
}
