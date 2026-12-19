package com.example.data

object CurriculumJava {
    val lessons: List<LessonContent> = listOf(
        LessonContent(
            id = "java_1",
            languageId = LanguageId.JAVA,
            orderIndex = 1,
            title = "JVM, structure de classe et types",
            summary = "Comprendre le bytecode Java, la méthode main(), les types primitifs, var et la gestion des String.",
            durationMinutes = 12,
            sections = listOf(
                LessonSection(
                    heading = "Écrire une fois, exécuter partout",
                    body = "Le compilateur javac transforme votre fichier .java en bytecode (.class) exécuté par la machine virtuelle JVM (Windows, Linux, macOS). Toute instruction vit dans une classe, et le programme démarre dans public static void main(String[] args).",
                    codeSnippet = """public class Main {
    public static void main(String[] args) {
        String nom = "Karim";
        int age = 26;
        double note = 17.5;
        boolean actif = true;
        var message = nom + " (" + age + " ans) -> " + note;

        System.out.println(message);
        System.out.println("Actif: " + actif);
    }
}""",
                    codeOutput = "Karim (26 ans) -> 17.5\nActif: true",
                    tip = "Le nom du fichier .java doit correspondre exactement (casse incluse) au nom de sa classe public."
                ),
                LessonSection(
                    heading = "Immutabilité de String et StringBuilder",
                    body = "En Java, un objet String ne peut jamais être modifié. Pour comparer son texte, utilisez toujours .equals(). Pour assembler beaucoup de texte dans une boucle, préférez StringBuilder afin d'éviter des copies inutiles.",
                    codeSnippet = """String a = new String("Java");
String b = "Java";
System.out.println("equals: " + a.equals(b));

StringBuilder sb = new StringBuilder();
for (int i = 1; i <= 3; i++) {
    sb.append("#").append(i).append(" ");
}
System.out.println(sb.toString().trim());""",
                    codeOutput = "equals: true\n#1 #2 #3"
                ),
                LessonSection(
                    heading = "Text blocks (Java 15+)",
                    body = "Les triples guillemets \"\"\" simplifient grandement l'écriture de SQL, HTML ou JSON multilignes.",
                    codeSnippet = """String json = \"\"\"
    {
      "langage": "Java",
      "version": 21
    }
    \"\"\";
System.out.println(json);""",
                    codeOutput = "{\n  \"langage\": \"Java\",\n  \"version\": 21\n}"
                )
            ),
            keyTakeaways = listOf(
                "Comparez toujours les String avec .equals() (jamais ==)",
                "final empêche la réaffectation d'une variable locale ou d'un champ",
                "StringBuilder est optimal pour concaténer dans une boucle"
            ),
            xpReward = 60
        ),
        LessonContent(
            id = "java_2",
            languageId = LanguageId.JAVA,
            orderIndex = 2,
            title = "Contrôle de flux, switch et tableaux",
            summary = "Maîtriser les conditions, les expressions switch modernes, les boucles for-each et les tableaux.",
            durationMinutes = 11,
            sections = listOf(
                LessonSection(
                    heading = "Expressions switch modernes (Java 14+)",
                    body = "La syntaxe avec flèche -> évite l'oubli de break et retourne directement une valeur.",
                    codeSnippet = """int jour = 6;
String type = switch (jour) {
    case 1, 2, 3, 4, 5 -> "Semaine";
    case 6, 7          -> "Week-end";
    default            -> "Invalide";
};
System.out.println(type);""",
                    codeOutput = "Week-end"
                ),
                LessonSection(
                    heading = "Tableaux fixes et boucle for améliorée",
                    body = "Un tableau Java possède une taille fixe définie à la création (.length). Utilisez for (Type x : tab) pour le parcourir sans manipuler d'indices.",
                    codeSnippet = """int[] scores = {75, 88, 92, 64};
int max = scores[0];
for (int s : scores) {
    if (s > max) max = s;
}
System.out.println("Meilleur: " + max + " sur " + scores.length);""",
                    codeOutput = "Meilleur: 92 sur 4",
                    tip = "La classe utilitaire java.util.Arrays fournit Arrays.sort(), Arrays.toString() et Arrays.copyOf()."
                )
            ),
            keyTakeaways = listOf(
                "switch avec -> n'a pas besoin de break et retourne une valeur",
                "tab.length est une propriété (sans parenthèses), str.length() est une méthode",
                "Privilégiez la boucle for-each dès que l'indice n'est pas nécessaire"
            ),
            xpReward = 60
        ),
        LessonContent(
            id = "java_3",
            languageId = LanguageId.JAVA,
            orderIndex = 3,
            title = "POO complète : encapsulation et héritage",
            summary = "Concevoir des classes propres avec private, constructeurs, héritage extends et interfaces.",
            durationMinutes = 14,
            sections = listOf(
                LessonSection(
                    heading = "Encapsulation et validation",
                    body = "Protégez les données internes avec private et validez toute modification dans les méthodes publiques afin de maintenir l'objet dans un état cohérent.",
                    codeSnippet = """public class Compte {
    private double solde;

    public Compte(double initial) {
        if (initial < 0) throw new IllegalArgumentException("Solde negatif");
        this.solde = initial;
    }

    public void deposer(double montant) {
        if (montant > 0) this.solde += montant;
    }

    public double getSolde() { return this.solde; }
}""",
                    codeOutput = "Solde garanti >= 0"
                ),
                LessonSection(
                    heading = "Interfaces et polymorphisme",
                    body = "Une interface définit un contrat (ce qu'un objet sait faire). Plusieurs classes peuvent l'implémenter différemment et être manipulées sous le même type.",
                    codeSnippet = """public interface Notifiable {
    void envoyer(String message);
}

public class EmailNotifier implements Notifiable {
    @Override
    public void envoyer(String message) {
        System.out.println("[EMAIL] " + message);
    }
}

Notifiable n = new EmailNotifier();
n.envoyer("Lecon terminee !");""",
                    codeOutput = "[EMAIL] Lecon terminee !",
                    tip = "L'annotation @Override demande au compilateur de vérifier que la signature redéfinit bien une méthode parente."
                ),
                LessonSection(
                    heading = "Héritage avec extends et super",
                    body = "Utilisez l'héritage pour une relation « est un » (ex: Developpeur extends Employe). Appelez super(...) en première ligne du constructeur enfant.",
                    codeSnippet = """class Employe {
    protected String nom;
    Employe(String nom) { this.nom = nom; }
    String role() { return "Employe"; }
}
class Dev extends Employe {
    Dev(String nom) { super(nom); }
    @Override String role() { return "Developpeur Java"; }
}""",
                    codeOutput = "Dev est un Employe spécialisé"
                )
            ),
            keyTakeaways = listOf(
                "Privilégiez la composition et les interfaces à l'héritage profond",
                "Gardez les champs private et validez les invariants dans le constructeur",
                "Utilisez toujours @Override lors d'une redéfinition"
            ),
            xpReward = 70
        ),
        LessonContent(
            id = "java_4",
            languageId = LanguageId.JAVA,
            orderIndex = 4,
            title = "record, enum, génériques et Optional",
            summary = "Écrire du Java moderne concis, sûr face au typage et protégé contre NullPointerException.",
            durationMinutes = 13,
            sections = listOf(
                LessonSection(
                    heading = "Records immuables et enums riches",
                    body = "Un record modélise un objet de données immuable en une seule ligne. Un enum peut porter des champs et méthodes.",
                    codeSnippet = """public enum Niveau {
    DEBUTANT(50), AVANCE(100);
    public final int xp;
    Niveau(int xp) { this.xp = xp; }
}

public record Etudiant(String nom, Niveau niveau) {}

Etudiant e = new Etudiant("Emma", Niveau.AVANCE);
System.out.println(e.nom() + " -> " + e.niveau().xp + " XP");""",
                    codeOutput = "Emma -> 100 XP"
                ),
                LessonSection(
                    heading = "Méthodes génériques et Optional<T>",
                    body = "Les génériques <T> évitent les casts dangereux. Optional<T> exprime explicitement qu'une valeur peut être absente sans retourner null à l'aveugle.",
                    codeSnippet = """import java.util.Optional;

Optional<String> pseudo = Optional.ofNullable(null);
String affiche = pseudo.orElse("Invité");
System.out.println("Bonjour " + affiche);

public static <T> T premier(T[] tab) {
    return tab[0];
}""",
                    codeOutput = "Bonjour Invité",
                    tip = "Évitez d'appeler .get() sur un Optional sans vérifier : utilisez .orElse(), .orElseThrow() ou .ifPresent()."
                )
            ),
            keyTakeaways = listOf(
                "record remplace des dizaines de lignes de boilerplate Java",
                "enum sécurise un ensemble fini de valeurs constantes",
                "Optional<T> réduit fortement les NullPointerException"
            ),
            xpReward = 65
        ),
        LessonContent(
            id = "java_5",
            languageId = LanguageId.JAVA,
            orderIndex = 5,
            title = "Collections et API Stream",
            summary = "Choisir entre ArrayList, HashSet, HashMap et chaîner filter, map, sorted et collect.",
            durationMinutes = 14,
            sections = listOf(
                LessonSection(
                    heading = "List, Set et Map au quotidien",
                    body = "Déclarez toujours vos variables par leur interface (List, Set, Map) pour rester flexible. List conserve l'ordre, Set garantit l'unicité, Map associe des clés uniques à des valeurs.",
                    codeSnippet = """import java.util.*;

List<String> langs = new ArrayList<>(List.of("Java", "C", "Python"));
Set<String> uniques = new HashSet<>(List.of("Java", "Java", "PHP"));
Map<String, Integer> scores = new HashMap<>();
scores.put("Java", 95);

System.out.println("Uniques: " + uniques.size());
System.out.println("PHP: " + scores.getOrDefault("PHP", 0));""",
                    codeOutput = "Uniques: 2\nPHP: 0"
                ),
                LessonSection(
                    heading = "Pipeline déclaratif avec Stream",
                    body = "L'API Stream permet de filtrer, transformer, trier et agréger des données sans modifier la collection source.",
                    codeSnippet = """List<Integer> nums = List.of(5, 12, 3, 18, 7, 20);
List<Integer> resultat = nums.stream()
    .filter(n -> n >= 10)
    .map(n -> n * 2)
    .sorted()
    .toList();

int somme = nums.stream().mapToInt(Integer::intValue).sum();
System.out.println(resultat + " | somme=" + somme);""",
                    codeOutput = "[24, 36, 40] | somme=65",
                    tip = "List.of(...), Set.of(...) et Map.of(...) créent des collections immuables très concises (attention : elles refusent les éléments null)."
                )
            ),
            keyTakeaways = listOf(
                "ArrayList (ordre/index), HashSet (unicité), HashMap (clé->valeur)",
                "getOrDefault(cle, 0) sécurise les lectures dans une Map",
                "Un Stream ne modifie jamais la collection d'origine"
            ),
            xpReward = 70
        ),
        LessonContent(
            id = "java_6",
            languageId = LanguageId.JAVA,
            orderIndex = 6,
            title = "Exceptions, fichiers NIO et threads",
            summary = "Sécuriser les ressources avec try-with-resources, manipuler Files.readString et lancer une tâche asynchrone.",
            durationMinutes = 14,
            sections = listOf(
                LessonSection(
                    heading = "try-with-resources",
                    body = "Toute ressource implémentant AutoCloseable (fichier, connexion réseau/DB) ouverte dans try (...) est automatiquement fermée en fin de bloc, même en cas d'exception.",
                    codeSnippet = """import java.io.IOException;
import java.nio.file.*;

Path chemin = Path.of("notes.txt");
try {
    Files.writeString(chemin, "CodeSprint Java hors ligne");
    String contenu = Files.readString(chemin);
    System.out.println(contenu);
} catch (IOException e) {
    System.err.println("Erreur fichier: " + e.getMessage());
}""",
                    codeOutput = "CodeSprint Java hors ligne"
                ),
                LessonSection(
                    heading = "Parallélisme simple avec ExecutorService",
                    body = "Plutôt que créer des Thread bruts, utilisez un pool géré par ExecutorService et fermez-le proprement dans un try-with-resources (Java 19+).",
                    codeSnippet = """import java.util.concurrent.*;

try (ExecutorService pool = Executors.newFixedThreadPool(2)) {
    Future<Integer> calcul = pool.submit(() -> 21 * 2);
    System.out.println("Resultat async: " + calcul.get());
}""",
                    codeOutput = "Resultat async: 42",
                    tip = "Les exceptions unchecked (IllegalArgumentException, IllegalStateException) signalent une erreur de programmation ; les exceptions checked (IOException) obligent l'appelant à les traiter."
                )
            ),
            keyTakeaways = listOf(
                "Utilisez toujours java.nio.file.Files et Path plutôt que l'ancienne API File",
                "try (Ressource r = ...) élimine les oublis de close()",
                "Capturez toujours les exceptions les plus spécifiques possible"
            ),
            xpReward = 75
        )
    )

    val exercises: List<ExerciseItem> = listOf(
        ExerciseItem(
            id = "java_ex_1",
            languageId = LanguageId.JAVA,
            lessonId = "java_1",
            orderIndex = 1,
            title = "Comparer deux String",
            difficulty = "Facile",
            prompt = "Remplacez la comparaison == par la méthode recommandée pour comparer le contenu de a et b.",
            contextCodeBefore = "String a = new String(\"OK\");\nString b = \"OK\";\nif (",
            contextCodeAfter = ") {\n    System.out.println(\"Identique\");\n}",
            starterInput = "a == b",
            blankPlaceholder = "a.equals(b)",
            hint = "Utilisez la méthode .equals(...) sur la chaîne a.",
            acceptedAnswers = listOf(
                "a.equals(b)",
                "b.equals(a)",
                "Objects.equals(a, b)"
            ),
            solutionCode = "a.equals(b)",
            expectedOutput = "Identique",
            explanation = "En Java, == compare les références mémoire des objets, alors que .equals() compare le texte."
        ),
        ExerciseItem(
            id = "java_ex_2",
            languageId = LanguageId.JAVA,
            lessonId = "java_4",
            orderIndex = 2,
            title = "Déclarer un record simple",
            difficulty = "Facile",
            prompt = "Déclarez un record public nommé Point contenant deux entiers int x et int y.",
            contextCodeBefore = "",
            contextCodeAfter = "",
            starterInput = "public record Point()",
            blankPlaceholder = "public record Point(int x, int y) {}",
            hint = "Écrivez public record Point(int x, int y) {}",
            acceptedAnswers = listOf(
                "public record Point(int x, int y) {}",
                "record Point(int x, int y) {}"
            ),
            solutionCode = "public record Point(int x, int y) {}",
            expectedOutput = "Record immuable généré",
            explanation = "Un record génère automatiquement constructeur, accesseurs x()/y(), equals, hashCode et toString."
        ),
        ExerciseItem(
            id = "java_ex_3",
            languageId = LanguageId.JAVA,
            lessonId = "java_5",
            orderIndex = 3,
            title = "Créer une ArrayList typée",
            difficulty = "Moyen",
            prompt = "Instanciez une nouvelle ArrayList contenant des éléments de type String.",
            contextCodeBefore = "",
            contextCodeAfter = "\nlangs.add(\"Java\");",
            starterInput = "List<String> langs = ",
            blankPlaceholder = "List<String> langs = new ArrayList<>();",
            hint = "Utilisez new ArrayList<>() et n'oubliez pas le point-virgule ;",
            acceptedAnswers = listOf(
                "List<String> langs = new ArrayList<>();",
                "List<String> langs = new ArrayList<String>();",
                "ArrayList<String> langs = new ArrayList<>();"
            ),
            solutionCode = "List<String> langs = new ArrayList<>();",
            expectedOutput = "langs = [Java]",
            explanation = "L'opérateur diamant <> infère automatiquement le type générique String."
        ),
        ExerciseItem(
            id = "java_ex_4",
            languageId = LanguageId.JAVA,
            lessonId = "java_5",
            orderIndex = 4,
            title = "Filtrer avec un Stream",
            difficulty = "Moyen",
            prompt = "Complétez la lambda dans .filter(...) pour ne garder que les nombres supérieurs à 10.",
            contextCodeBefore = "List<Integer> grand = nums.stream()\n    .filter(",
            contextCodeAfter = ")\n    .toList();",
            starterInput = "n -> ",
            blankPlaceholder = "n -> n > 10",
            hint = "Écrivez une expression lambda retournant un booléen : n -> n > 10",
            acceptedAnswers = listOf("n -> n > 10", "x -> x > 10"),
            solutionCode = "n -> n > 10",
            expectedOutput = "Uniquement les entiers > 10",
            explanation = "La méthode filter accepte un Predicate (lambda retournant true/false)."
        ),
        ExerciseItem(
            id = "java_ex_5",
            languageId = LanguageId.JAVA,
            lessonId = "java_4",
            orderIndex = 5,
            title = "Valeur par défaut Optional",
            difficulty = "Avancé",
            prompt = "Récupérez le texte contenu dans optNom ou \"Invité\" s'il est vide.",
            contextCodeBefore = "Optional<String> optNom = Optional.empty();\nString nom = ",
            contextCodeAfter = ";",
            starterInput = "optNom.",
            blankPlaceholder = "optNom.orElse(\"Invité\")",
            hint = "La méthode orElse(\"...\") fournit la valeur de repli.",
            acceptedAnswers = listOf(
                "optNom.orElse(\"Invité\")",
                "optNom.orElse(\"Invite\")"
            ),
            solutionCode = "optNom.orElse(\"Invité\")",
            expectedOutput = "Invité",
            explanation = "orElse() évite tout NoSuchElementException lorsque l'Optional est vide."
        )
    )

    val quizzes: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "java_q_1",
            languageId = LanguageId.JAVA,
            prompt = "Comment comparer correctement le contenu de deux String s1 et s2 ?",
            options = listOf("s1 == s2", "s1.equals(s2)", "s1 === s2", "s1.same(s2)"),
            correctIndex = 1,
            explanation = "equals() compare les caractères. == ne compare que les adresses mémoire."
        ),
        QuizQuestion(
            id = "java_q_2",
            languageId = LanguageId.JAVA,
            prompt = "Quelle collection garantit automatiquement l'absence de doublons ?",
            options = listOf("ArrayList", "LinkedList", "HashSet", "ArrayDeque"),
            correctIndex = 2,
            explanation = "Set (dont HashSet) refuse les éléments en double selon equals/hashCode."
        ),
        QuizQuestion(
            id = "java_q_3",
            languageId = LanguageId.JAVA,
            prompt = "Quel mot-clé empêche la réaffectation d'une variable locale ?",
            options = listOf("const", "static", "final", "locked"),
            correctIndex = 2,
            explanation = "En Java, final rend une variable non réassignable après son initialisation."
        ),
        QuizQuestion(
            id = "java_q_4",
            languageId = LanguageId.JAVA,
            prompt = "Quelle méthode de Stream transforme chaque élément en un autre ?",
            options = listOf("filter()", "map()", "count()", "peek()"),
            correctIndex = 1,
            explanation = "map() applique une fonction de transformation à chaque élément du flux."
        ),
        QuizQuestion(
            id = "java_q_5",
            languageId = LanguageId.JAVA,
            prompt = "Quel type de retour doit avoir la méthode main en Java ?",
            options = listOf("int", "void", "String", "boolean"),
            correctIndex = 1,
            explanation = "La signature d'entrée standard est public static void main(String[] args)."
        ),
        QuizQuestion(
            id = "java_q_6",
            languageId = LanguageId.JAVA,
            prompt = "À quoi sert un bloc try-with-resources ?",
            options = listOf("Accélérer les boucles", "Fermer automatiquement les ressources AutoCloseable", "Ignorer les erreurs", "Compiler plus vite"),
            correctIndex = 1,
            explanation = "Il appelle close() automatiquement en fin de bloc, évitant toute fuite de fichier ou connexion."
        ),
        QuizQuestion(
            id = "java_q_7",
            languageId = LanguageId.JAVA,
            prompt = "Quelle classe est optimale pour concaténer des centaines de chaînes dans une boucle ?",
            options = listOf("String", "StringBuilder", "Character", "Object"),
            correctIndex = 1,
            explanation = "String étant immuable, StringBuilder modifie un tampon interne sans copier à chaque itération."
        ),
        QuizQuestion(
            id = "java_q_8",
            languageId = LanguageId.JAVA,
            prompt = "Quelle annotation vérifie qu'une méthode redéfinit bien celle de sa super-classe ?",
            options = listOf("@Static", "@Override", "@Final", "@Record"),
            correctIndex = 1,
            explanation = "@Override génère une erreur de compilation si la signature ne correspond pas à la classe parente ou interface."
        )
    )
}
