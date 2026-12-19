package com.example.data

object CurriculumJavaScript {
    val lessons: List<LessonContent> = listOf(
        LessonContent(
            id = "js_1",
            languageId = LanguageId.JAVASCRIPT,
            orderIndex = 1,
            title = "const, let, types et égalité stricte",
            summary = "Maîtriser JavaScript moderne (ES6+), la portée de bloc, === et les template literals.",
            durationMinutes = 10,
            sections = listOf(
                LessonSection(
                    heading = "Préférer const par défaut",
                    body = "Utilisez const pour toute référence stable et let uniquement lorsque la variable doit être réassignée. Évitez var dont la portée de fonction est source de bugs subtils.",
                    codeSnippet = """const lang = "JavaScript";
let score = 80;
score += 15;
const actif = true;
let vide = null;

console.log(`${'$'}{lang} -> ${'$'}{score}/100`);
console.log(typeof lang, typeof score, typeof actif);""",
                    codeOutput = "JavaScript -> 95/100\nstring number boolean",
                    tip = "const n'empêche pas de modifier les propriétés internes d'un objet ou d'un tableau, seulement de réassigner la variable."
                ),
                LessonSection(
                    heading = "Égalité stricte (===) vs faible (==)",
                    body = "L'opérateur == convertit silencieusement les types (\"5\" == 5 vaut true, 0 == false vaut true). Utilisez systématiquement === et !==.",
                    codeSnippet = """console.log("5" == 5);   // true (piege)
console.log("5" === 5);  // false (fiable)
console.log(Number("42") + 8);""",
                    codeOutput = "true\nfalse\n50"
                ),
                LessonSection(
                    heading = "Valeurs falsy et court-circuit",
                    body = "En JS, false, 0, \"\", null, undefined et NaN sont évalués à faux dans une condition. Les opérateurs && et || s'arrêtent dès que le résultat est connu.",
                    codeSnippet = """const saisie = "";
const pseudo = saisie || "Invité";
console.log(pseudo);""",
                    codeOutput = "Invité"
                )
            ),
            keyTakeaways = listOf(
                "Utilisez const par défaut, let si réaffectation, jamais var",
                "=== compare à la fois la valeur et le type",
                "Les backticks `...` permettent les chaînes multilignes et \${expr}"
            ),
            xpReward = 60
        ),
        LessonContent(
            id = "js_2",
            languageId = LanguageId.JAVASCRIPT,
            orderIndex = 2,
            title = "Fonctions fléchées, closures et spread",
            summary = "Écrire des fonctions expressives, comprendre la fermeture lexicale et utiliser ... sans mutation.",
            durationMinutes = 11,
            sections = listOf(
                LessonSection(
                    heading = "Fonctions fléchées et paramètres par défaut",
                    body = "Sans accolades, une fonction fléchée retourne implicitement l'expression. Elles sont idéales pour les callbacks courts et conservent le contexte lexical de this.",
                    codeSnippet = """const addition = (a, b = 0) => a + b;
const saluer = (nom = "dev") => `Salut ${'$'}{nom} !`;

console.log(addition(4, 6));
console.log(addition(9));
console.log(saluer("Chloé"));""",
                    codeOutput = "10\n9\nSalut Chloé !"
                ),
                LessonSection(
                    heading = "Comprendre les closures",
                    body = "Une closure est une fonction qui mémorise les variables de son environnement de création même après la fin de la fonction parente.",
                    codeSnippet = """function creerCompteur(depart = 0) {
  let count = depart;
  return () => ++count;
}

const next = creerCompteur(10);
console.log(next(), next(), next());""",
                    codeOutput = "11 12 13"
                ),
                LessonSection(
                    heading = "Opérateurs rest et spread (...)",
                    body = "Spread déploie les éléments d'un tableau ou objet dans une copie neuve. Rest rassemble un nombre variable d'arguments en tableau.",
                    codeSnippet = """const base = [1, 2];
const etendu = [...base, 3, 4];

const somme = (...nums) => nums.reduce((a, b) => a + b, 0);
console.log(etendu, "| somme:", somme(5, 10, 15));""",
                    codeOutput = "[1, 2, 3, 4] | somme: 30",
                    tip = "Le spread réalise une copie superficielle (shallow copy) : parfait pour éviter de muter un état React/Compose."
                )
            ),
            keyTakeaways = listOf(
                "x => x * 2 retourne directement le résultat sans écrire return",
                "Une closure encapsule proprement un état privé",
                "[...a, ...b] et { ...obj, cle: val } évitent les mutations directes"
            ),
            xpReward = 65
        ),
        LessonContent(
            id = "js_3",
            languageId = LanguageId.JAVASCRIPT,
            orderIndex = 3,
            title = "Objets, déstructuration, ?. et ??",
            summary = "Manipuler les objets JSON en toute sécurité sans jamais planter sur Cannot read properties of undefined.",
            durationMinutes = 11,
            sections = listOf(
                LessonSection(
                    heading = "Déstructuration et raccourcis",
                    body = "Extrayez des propriétés d'un objet ou renommez-les en une ligne, avec valeurs par défaut intégrées.",
                    codeSnippet = """const user = { nom: "Léo", xp: 420 };
const { nom, xp, role = "membre" } = user;
const maj = { ...user, xp: xp + 50 };

console.log(`${'$'}{nom} (${'$'}{role}) -> ${'$'}{maj.xp} XP`);""",
                    codeOutput = "Léo (membre) -> 470 XP"
                ),
                LessonSection(
                    heading = "Chaînage optionnel (?.) et coalescence (??)",
                    body = "?. retourne undefined au lieu de lever une erreur si une propriété intermédiaire est absente. ?? ne remplace QUE null ou undefined (contrairement à || qui remplace aussi 0 ou \"\").",
                    codeSnippet = """const reponse = { profil: { score: 0 } };
const ville = reponse.profil?.adresse?.ville ?? "Non renseignée";
const score = reponse.profil?.score ?? 100;

console.log(ville, "| score:", score);""",
                    codeOutput = "Non renseignée | score: 0",
                    tip = "Préférez ?? à || pour les nombres ou booléens : 0 || 100 renvoie 100, alors que 0 ?? 100 préserve 0."
                ),
                LessonSection(
                    heading = "Parcourir un objet proprement",
                    body = "Object.keys(), Object.values() et Object.entries() transforment un objet en tableaux facilement itérables.",
                    codeSnippet = """const stats = { c: 80, py: 95 };
for (const [lang, pct] of Object.entries(stats)) {
  console.log(`${'$'}{lang.toUpperCase()}: ${'$'}{pct}%`);
}""",
                    codeOutput = "C: 80%\nPY: 95%"
                )
            ),
            keyTakeaways = listOf(
                "?. sécurise les lectures profondes dans les réponses JSON",
                "?? ne déclenche la valeur de secours que sur null ou undefined",
                "Object.entries(obj) facilite la boucle sur clés et valeurs"
            ),
            xpReward = 60
        ),
        LessonContent(
            id = "js_4",
            languageId = LanguageId.JAVASCRIPT,
            orderIndex = 4,
            title = "Tableaux modernes : map, filter, reduce",
            summary = "Transformer, filtrer, rechercher et agréger des listes de données avec un style fonctionnel.",
            durationMinutes = 12,
            sections = listOf(
                LessonSection(
                    heading = "Chaîner filter() et map()",
                    body = "filter conserve les éléments validant un test ; map transforme chaque élément. Aucune des deux ne modifie le tableau original.",
                    codeSnippet = """const notes = [8, 14, 17, 6, 19];
const mentions = notes
  .filter(n => n >= 12)
  .map(n => `${'$'}{n}/20`);
console.log(mentions);""",
                    codeOutput = "['14/20', '17/20', '19/20']"
                ),
                LessonSection(
                    heading = "reduce(), find(), some() et every()",
                    body = "reduce agrège en une seule valeur. find renvoie le premier élément correspondant. some teste si au moins un élément correspond ; every si tous correspondent.",
                    codeSnippet = """const panier = [
  { nom: "Livre C", prix: 25 },
  { nom: "Cours JS", prix: 40 }
];
const total = panier.reduce((acc, item) => acc + item.prix, 0);
const cher = panier.find(item => item.prix > 30);
const tousPositifs = panier.every(item => item.prix > 0);

console.log(total, cher?.nom, tousPositifs);""",
                    codeOutput = "65 Cours JS true",
                    tip = "Pour trier des nombres, passez toujours un comparateur : nums.sort((a, b) => a - b). Sans comparateur, JavaScript trie alphabétiquement (10 avant 2) !"
                )
            ),
            keyTakeaways = listOf(
                "map/filter retournent un nouveau tableau sans mutation",
                "Donnez toujours une valeur initiale à reduce(..., 0)",
                "sort((a, b) => a - b) évite le tri alphabétique piégeux des nombres"
            ),
            xpReward = 65
        ),
        LessonContent(
            id = "js_5",
            languageId = LanguageId.JAVASCRIPT,
            orderIndex = 5,
            title = "DOM, événements et localStorage",
            summary = "Rendre une page web interactive : sélection d'éléments, écouteurs de clics et persistance hors ligne.",
            durationMinutes = 12,
            sections = listOf(
                LessonSection(
                    heading = "Sélectionner et mettre à jour le DOM",
                    body = "querySelector cible un élément via un sélecteur CSS. Utilisez textContent (jamais innerHTML avec des données utilisateur) pour prévenir les failles XSS.",
                    codeSnippet = """const titre = document.querySelector('#titre');
const btn = document.querySelector('.valider');

titre.textContent = "Cours JavaScript prêt";
btn.addEventListener('click', () => {
  titre.classList.toggle('actif');
});""",
                    codeOutput = "Interaction clic liée sans faille XSS"
                ),
                LessonSection(
                    heading = "Persistance locale avec localStorage",
                    body = "localStorage sauvegarde des paires clé-valeur dans le navigateur même après fermeture de l'onglet. Sérialisez les objets avec JSON.stringify et relisez-les avec JSON.parse.",
                    codeSnippet = """const prefs = { theme: "sombre", lang: "fr" };
localStorage.setItem("prefs", JSON.stringify(prefs));

const relu = JSON.parse(localStorage.getItem("prefs") ?? "{}");
console.log(relu.theme);""",
                    codeOutput = "sombre",
                    tip = "Enveloppez JSON.parse() dans un try/catch pour gérer proprement une valeur locale corrompue ou vide."
                )
            ),
            keyTakeaways = listOf(
                "Utilisez textContent plutôt que innerHTML pour éviter les injections XSS",
                "addEventListener permet d'attacher plusieurs gestionnaires propres",
                "localStorage ne stocke que des chaînes : passez par JSON.stringify/parse"
            ),
            xpReward = 65
        ),
        LessonContent(
            id = "js_6",
            languageId = LanguageId.JAVASCRIPT,
            orderIndex = 6,
            title = "Asynchrone : Promises, async/await et fetch",
            summary = "Maîtriser le code non bloquant, l'enchaînement de requêtes et la parallélisation avec Promise.all.",
            durationMinutes = 13,
            sections = listOf(
                LessonSection(
                    heading = "Syntaxe async / await et try/catch",
                    body = "Une fonction async retourne toujours une Promesse. await suspend son exécution locale jusqu'à résolution sans jamais figer l'interface.",
                    codeSnippet = """async function chargerDonnees() {
  try {
    const res = await Promise.resolve({ statut: "OK", xp: 120 });
    console.log(res.statut, res.xp);
  } catch (err) {
    console.error("Erreur:", err);
  } finally {
    console.log("Termine");
  }
}
chargerDonnees();""",
                    codeOutput = "OK 120\nTermine"
                ),
                LessonSection(
                    heading = "Appeler une API avec fetch()",
                    body = "fetch() ne rejette pas sur un code HTTP 404 ou 500 ! Vérifiez toujours if (!res.ok) avant d'appeler await res.json().",
                    codeSnippet = """async function getProfil(url) {
  const res = await fetch(url);
  if (!res.ok) {
    throw new Error(`HTTP ${'$'}{res.status}`);
  }
  return await res.json();
}""",
                    codeOutput = "Gestion propre des erreurs HTTP 4xx / 5xx",
                    tip = "Si deux appels indépendants doivent être exécutés, lancez-les en parallèle avec Promise.all() au lieu de deux await successifs."
                ),
                LessonSection(
                    heading = "Exécution parallèle avec Promise.all",
                    body = "Promise.all lance toutes les tâches simultanément et renvoie un tableau de résultats dans le même ordre.",
                    codeSnippet = """const [cours, quiz] = await Promise.all([
  Promise.resolve("6 lecons JS"),
  Promise.resolve("8 questions")
]);
console.log(`${'$'}{cours} + ${'$'}{quiz}`);""",
                    codeOutput = "6 lecons JS + 8 questions"
                )
            ),
            keyTakeaways = listOf(
                "Vérifiez toujours res.ok après un appel fetch()",
                "Encadrez vos await avec try / catch / finally",
                "Promise.all([...]) divise le temps d'attente des tâches indépendantes"
            ),
            xpReward = 75
        )
    )

    val exercises: List<ExerciseItem> = listOf(
        ExerciseItem(
            id = "js_ex_1",
            languageId = LanguageId.JAVASCRIPT,
            lessonId = "js_1",
            orderIndex = 1,
            title = "Égalité stricte",
            difficulty = "Facile",
            prompt = "Complétez la condition pour vérifier avec égalité stricte que count vaut le nombre 5.",
            contextCodeBefore = "const count = \"5\";\nif (",
            contextCodeAfter = ") {\n  console.log(\"Exact\");\n}",
            starterInput = "count == 5",
            blankPlaceholder = "count === 5",
            hint = "Utilisez le triple égal === pour comparer à la fois valeur et type.",
            acceptedAnswers = listOf("count === 5", "5 === count"),
            solutionCode = "count === 5",
            expectedOutput = "false (\"5\" est une string, pas un number)",
            explanation = "\"5\" == 5 est vrai par conversion automatique, mais \"5\" === 5 est faux et évite de nombreux bugs."
        ),
        ExerciseItem(
            id = "js_ex_2",
            languageId = LanguageId.JAVASCRIPT,
            lessonId = "js_2",
            orderIndex = 2,
            title = "Fonction fléchée",
            difficulty = "Facile",
            prompt = "Déclarez une fonction fléchée const doubler qui prend n et retourne n * 2 sans accolades.",
            contextCodeBefore = "",
            contextCodeAfter = "\nconsole.log(doubler(7));",
            starterInput = "const doubler = ",
            blankPlaceholder = "const doubler = n => n * 2;",
            hint = "Écrivez n => n * 2 (ou (n) => n * 2).",
            acceptedAnswers = listOf(
                "const doubler = n => n * 2;",
                "const doubler = (n) => n * 2;",
                "const doubler = n => n * 2",
                "const doubler = (n) => n * 2"
            ),
            solutionCode = "const doubler = n => n * 2;",
            expectedOutput = "14",
            explanation = "Sans accolades, la fonction fléchée retourne implicitement la valeur de l'expression."
        ),
        ExerciseItem(
            id = "js_ex_3",
            languageId = LanguageId.JAVASCRIPT,
            lessonId = "js_3",
            orderIndex = 3,
            title = "Chaînage optionnel sécurisé",
            difficulty = "Moyen",
            prompt = "Accédez à la propriété ville dans user.adresse sans erreur si adresse est undefined.",
            contextCodeBefore = "const user = {};\nconst ville = ",
            contextCodeAfter = ";",
            starterInput = "user.adresse.ville",
            blankPlaceholder = "user.adresse?.ville",
            hint = "Insérez ?. juste après adresse.",
            acceptedAnswers = listOf(
                "user.adresse?.ville",
                "user?.adresse?.ville"
            ),
            solutionCode = "user.adresse?.ville",
            expectedOutput = "undefined (sans erreur)",
            explanation = "?. stoppe l'évaluation et renvoie undefined si adresse est null ou undefined."
        ),
        ExerciseItem(
            id = "js_ex_4",
            languageId = LanguageId.JAVASCRIPT,
            lessonId = "js_4",
            orderIndex = 4,
            title = "Transformer avec .map()",
            difficulty = "Moyen",
            prompt = "Complétez l'appel .map() pour mettre chaque mot du tableau en majuscules.",
            contextCodeBefore = "const mots = [\"c\", \"php\", \"js\"];\nconst upper = mots.",
            contextCodeAfter = ";",
            starterInput = "map(m => )",
            blankPlaceholder = "map(m => m.toUpperCase())",
            hint = "Utilisez la méthode .toUpperCase() sur m.",
            acceptedAnswers = listOf(
                "map(m => m.toUpperCase())",
                "map((m) => m.toUpperCase())"
            ),
            solutionCode = "map(m => m.toUpperCase())",
            expectedOutput = "['C', 'PHP', 'JS']",
            explanation = "map() crée un nouveau tableau contenant le résultat de m.toUpperCase() pour chaque élément."
        ),
        ExerciseItem(
            id = "js_ex_5",
            languageId = LanguageId.JAVASCRIPT,
            lessonId = "js_4",
            orderIndex = 5,
            title = "Calculer une somme avec reduce",
            difficulty = "Avancé",
            prompt = "Complétez reduce pour additionner tous les nombres de nums en partant de 0.",
            contextCodeBefore = "const nums = [10, 20, 30];\nconst total = nums.",
            contextCodeAfter = ";",
            starterInput = "reduce((acc, n) => , 0)",
            blankPlaceholder = "reduce((acc, n) => acc + n, 0)",
            hint = "Retournez acc + n dans la fonction de réduction.",
            acceptedAnswers = listOf(
                "reduce((acc, n) => acc + n, 0)",
                "reduce((a, b) => a + b, 0)"
            ),
            solutionCode = "reduce((acc, n) => acc + n, 0)",
            expectedOutput = "60",
            explanation = "acc accumule la somme à chaque itération en démarrant à la valeur initiale 0."
        )
    )

    val quizzes: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "js_q_1",
            languageId = LanguageId.JAVASCRIPT,
            prompt = "Que retourne \"5\" === 5 en JavaScript ?",
            options = listOf("true", "false", "undefined", "TypeError"),
            correctIndex = 1,
            explanation = "=== compare valeur et type : une chaîne et un nombre ne sont pas strictement égaux."
        ),
        QuizQuestion(
            id = "js_q_2",
            languageId = LanguageId.JAVASCRIPT,
            prompt = "Quelle méthode crée un nouveau tableau en gardant seulement certains éléments ?",
            options = listOf("push()", "filter()", "forEach()", "slice()"),
            correctIndex = 1,
            explanation = "filter() retourne un nouveau tableau ne contenant que les éléments validant le prédicat."
        ),
        QuizQuestion(
            id = "js_q_3",
            languageId = LanguageId.JAVASCRIPT,
            prompt = "Que fait const [a, b] = [10, 20]; ?",
            options = listOf("Crée une erreur", "Affecte a = 10 et b = 20", "Fusionne le tableau", "Compare a et b"),
            correctIndex = 1,
            explanation = "La déstructuration de tableau extrait les valeurs par position dans les variables a et b."
        ),
        QuizQuestion(
            id = "js_q_4",
            languageId = LanguageId.JAVASCRIPT,
            prompt = "Quel mot-clé met en pause une fonction async jusqu'à la résolution d'une Promesse ?",
            options = listOf("pause", "defer", "await", "yield"),
            correctIndex = 2,
            explanation = "await attend la résolution ou le rejet de la Promesse sans bloquer le fil principal."
        ),
        QuizQuestion(
            id = "js_q_5",
            languageId = LanguageId.JAVASCRIPT,
            prompt = "Comment copier un tableau arr en ajoutant 4 sans modifier arr ?",
            options = listOf("arr.push(4)", "[...arr, 4]", "arr + [4]", "copy(arr, 4)"),
            correctIndex = 1,
            explanation = "L'opérateur spread ... étend les éléments existants dans un tout nouveau tableau."
        ),
        QuizQuestion(
            id = "js_q_6",
            languageId = LanguageId.JAVASCRIPT,
            prompt = "Que retourne 0 ?? 100 en JavaScript ?",
            options = listOf("100", "0", "false", "null"),
            correctIndex = 1,
            explanation = "?? ne remplace que null et undefined. Comme 0 est une valeur définie, il est conservé."
        ),
        QuizQuestion(
            id = "js_q_7",
            languageId = LanguageId.JAVASCRIPT,
            prompt = "Quelle propriété DOM insère du texte en toute sécurité contre les failles XSS ?",
            options = listOf("innerHTML", "outerHTML", "textContent", "eval()"),
            correctIndex = 2,
            explanation = "textContent traite la chaîne comme du texte brut sans jamais l'interpréter comme du HTML."
        ),
        QuizQuestion(
            id = "js_q_8",
            languageId = LanguageId.JAVASCRIPT,
            prompt = "Comment trier correctement le tableau [10, 2, 30] par ordre croissant ?",
            options = listOf("nums.sort()", "nums.sort((a, b) => a - b)", "nums.order()", "sort(nums)"),
            correctIndex = 1,
            explanation = "Sans comparateur, sort() convertit les nombres en chaînes et place 10 avant 2."
        )
    )
}
