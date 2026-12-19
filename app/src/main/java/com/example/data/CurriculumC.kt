package com.example.data

object CurriculumC {
    val lessons: List<LessonContent> = listOf(
        LessonContent(
            id = "c_1",
            languageId = LanguageId.C,
            orderIndex = 1,
            title = "Syntaxe, compilation et types primitifs",
            summary = "Cycle de compilation GCC, structure d'un programme C, types numériques et entrées/sorties formatées.",
            durationMinutes = 12,
            sections = listOf(
                LessonSection(
                    heading = "Du code source à l'exécutable",
                    body = "Le langage C est compilé : un compilateur comme GCC traduit votre fichier .c en code machine natif ultra-rapide. Tout programme commence dans la fonction main(). L'en-tête <stdio.h> fournit les entrées/sorties standards comme printf et scanf.",
                    codeSnippet = """#include <stdio.h>

int main(void) {
    printf("Compilation reussie !\n");
    return 0;
}
// Terminal : gcc -Wall -Wextra main.c -o app && ./app""",
                    codeOutput = "Compilation reussie !",
                    tip = "Activez toujours les drapeaux -Wall -Wextra lors de la compilation pour détecter les erreurs subtiles très tôt."
                ),
                LessonSection(
                    heading = "Types primitifs et spécificateurs",
                    body = "En C, chaque variable a un type fixe déterminant sa taille en mémoire : char (1 octet), int (généralement 4 octets), float (simple précision), double (double précision). Les qualificateurs unsigned et long adaptent la plage de valeurs.",
                    codeSnippet = """#include <stdio.h>

int main(void) {
    int age = 24;
    unsigned int population = 68000000U;
    double pi = 3.14159265;
    char grade = 'A';
    const int MAX_VIES = 3;

    printf("Age: %d | Pop: %u\n", age, population);
    printf("Pi: %.4f | Grade: %c | Vies: %d\n", pi, grade, MAX_VIES);
    printf("sizeof(double) = %zu octets\n", sizeof(pi));
    return 0;
}""",
                    codeOutput = "Age: 24 | Pop: 68000000\nPi: 3.1416 | Grade: A | Vies: 3\nsizeof(double) = 8 octets"
                ),
                LessonSection(
                    heading = "Lire une saisie clavier avec scanf",
                    body = "scanf lit une entrée formatée depuis le clavier. Comme elle doit écrire la valeur dans votre variable, elle exige son adresse mémoire grâce à l'opérateur & (sauf pour un tableau de caractères).",
                    codeSnippet = """int nombre = 0;
printf("Entrez un entier : ");
if (scanf("%d", &nombre) == 1) {
    printf("Vous avez saisi : %d\n", nombre);
} else {
    printf("Entree invalide.\n");
}""",
                    codeOutput = "Entrez un entier : 42\nVous avez saisi : 42",
                    tip = "Vérifiez toujours la valeur de retour de scanf (nombre de champs lus) pour éviter d'utiliser une variable non initialisée."
                )
            ),
            keyTakeaways = listOf(
                "main() retourne 0 en cas de succès, une valeur non nulle en cas d'erreur",
                "%d (int), %u (unsigned), %.2f (float/double), %c (char), %zu (size_t)",
                "Compilez avec gcc -Wall -Wextra pour repérer immédiatement les pièges"
            ),
            xpReward = 60
        ),
        LessonContent(
            id = "c_2",
            languageId = LanguageId.C,
            orderIndex = 2,
            title = "Opérateurs, conditions et boucles",
            summary = "Maîtriser les expressions logiques, if/else, switch, for, while et do-while sans pièges.",
            durationMinutes = 12,
            sections = listOf(
                LessonSection(
                    heading = "Arithmétique entière et opérateurs logiques",
                    body = "En C, la division entre deux int est une division entière (7 / 2 vaut 3). L'opérateur modulo % donne le reste (7 % 2 vaut 1). Pour obtenir un décimal, convertissez un opérande avec (double). Les booléens utilisent 0 pour faux et toute autre valeur pour vrai.",
                    codeSnippet = """int a = 7, b = 2;
printf("Entiere: %d | Reste: %d\n", a / b, a % b);
printf("Reelle: %.2f\n", (double)a / b);

// Court-circuit logique : b != 0 protège la division
if (b != 0 && a / b >= 3) {
    printf("Condition validee\n");
}""",
                    codeOutput = "Entiere: 3 | Reste: 1\nReelle: 3.50\nCondition validee"
                ),
                LessonSection(
                    heading = "switch et opérateur ternaire",
                    body = "switch est idéal pour comparer une variable entière ou char à plusieurs constantes. L'opérateur ternaire (cond ? valSiVrai : valSiFaux) simplifie une affectation conditionnelle courte.",
                    codeSnippet = """char choix = 'B';
switch (choix) {
    case 'A': printf("Debutant\n"); break;
    case 'B': printf("Intermediaire\n"); break;
    case 'C': printf("Avance\n"); break;
    default:  printf("Inconnu\n");
}
int score = 72;
const char *statut = (score >= 50) ? "Valide" : "Echec";
printf("Statut: %s\n", statut);""",
                    codeOutput = "Intermediaire\nStatut: Valide",
                    tip = "Oublier break; provoque un « fall-through » : les cas suivants sont exécutés automatiquement."
                ),
                LessonSection(
                    heading = "Boucles for, while, break et continue",
                    body = "Utilisez for quand le nombre d'itérations est connu, while quand la condition évolue dynamiquement, et do-while quand le bloc doit tourner au moins une fois. break sort de la boucle, continue passe directement à l'itération suivante.",
                    codeSnippet = """int somme = 0;
for (int i = 1; i <= 10; i++) {
    if (i % 2 != 0) continue; // ignore les impairs
    somme += i;
}
printf("Somme des pairs (1..10) = %d\n", somme);

int n = 3;
while (n > 0) {
    printf("%d... ", n--);
}
printf("Partez !\n");""",
                    codeOutput = "Somme des pairs (1..10) = 30\n3... 2... 1... Partez !"
                )
            ),
            keyTakeaways = listOf(
                "Cast (double)a / b pour éviter la troncature entière",
                "Ne confondez jamais = (affectation) et == (comparaison)",
                "break quitte une boucle ou un switch ; continue saute à l'itération suivante"
            ),
            xpReward = 60
        ),
        LessonContent(
            id = "c_3",
            languageId = LanguageId.C,
            orderIndex = 3,
            title = "Fonctions, portée et tableaux",
            summary = "Structurer un projet avec des prototypes, comprendre la pile d'appels et manipuler les tableaux 1D/2D.",
            durationMinutes = 13,
            sections = listOf(
                LessonSection(
                    heading = "Prototypes et passage par valeur",
                    body = "En C, une fonction doit être déclarée avant d'être appelée. Par défaut, les arguments sont copiés (passage par valeur) : modifier le paramètre local n'affecte pas la variable d'origine dans main().",
                    codeSnippet = """#include <stdio.h>

int factorielle(int n); // prototype

int main(void) {
    printf("5! = %d\n", factorielle(5));
    return 0;
}

int factorielle(int n) {
    if (n <= 1) return 1;
    return n * factorielle(n - 1);
}""",
                    codeOutput = "5! = 120"
                ),
                LessonSection(
                    heading = "Tableaux statiques et passage en paramètre",
                    body = "Un tableau stocke des éléments contigus en mémoire de même type. Lorsque vous passez un tableau à une fonction, seule l'adresse du premier élément est transmise : il faut donc toujours passer sa taille n en argument.",
                    codeSnippet = """double moyenne(const int tab[], int taille) {
    int total = 0;
    for (int i = 0; i < taille; i++) {
        total += tab[i];
    }
    return (double)total / taille;
}

int main(void) {
    int notes[] = {14, 16, 18, 12};
    int n = sizeof(notes) / sizeof(notes[0]);
    printf("Moyenne = %.2f\n", moyenne(notes, n));
    return 0;
}""",
                    codeOutput = "Moyenne = 15.00",
                    tip = "Le mot-clé const devant int tab[] interdit à la fonction de modifier accidentellement vos données."
                ),
                LessonSection(
                    heading = "Tableaux multidimensionnels",
                    body = "Un tableau 2D (matrice) se parcourt avec deux boucles imbriquées. Les lignes sont rangées consécutivement en mémoire.",
                    codeSnippet = """int grille[2][3] = {
    {1, 2, 3},
    {4, 5, 6}
};
for (int r = 0; r < 2; r++) {
    for (int c = 0; c < 3; c++) {
        printf("%d ", grille[r][c]);
    }
    printf("\n");
}""",
                    codeOutput = "1 2 3 \n4 5 6 "
                )
            ),
            keyTakeaways = listOf(
                "Déclarez vos prototypes en tête de fichier (ou dans un fichier .h)",
                "sizeof(tab)/sizeof(tab[0]) ne fonctionne que dans le bloc où le tableau est déclaré",
                "Ajoutez const aux paramètres tableau qui ne doivent être que lus"
            ),
            xpReward = 65
        ),
        LessonContent(
            id = "c_4",
            languageId = LanguageId.C,
            orderIndex = 4,
            title = "Chaînes de caractères et <string.h>",
            summary = "Comprendre la terminaison nulle '\\0', comparer et copier sans débordement de tampon.",
            durationMinutes = 11,
            sections = listOf(
                LessonSection(
                    heading = "Une chaîne est un tableau de char",
                    body = "En C, il n'existe pas de type string natif. Une chaîne est un tableau de char terminé par le caractère nul '\\0'. Il faut toujours réserver 1 octet supplémentaire pour ce terminateur.",
                    codeSnippet = """#include <stdio.h>
#include <string.h>

int main(void) {
    char mot[16] = "CodeSprint";
    printf("Texte: %s\n", mot);
    printf("Longueur: %zu | Capacite: %zu\n", strlen(mot), sizeof(mot));
    return 0;
}""",
                    codeOutput = "Texte: CodeSprint\nLongueur: 10 | Capacite: 16"
                ),
                LessonSection(
                    heading = "Comparer et copier en sécurité",
                    body = "L'opérateur == compare les adresses, pas le texte ! Utilisez strcmp() (qui renvoie 0 si les chaînes sont identiques). Pour éviter les buffer overflows, préférez snprintf() à strcpy/strcat.",
                    codeSnippet = """char a[] = "python";
char b[] = "python";
if (strcmp(a, b) == 0) {
    printf("Chaines identiques\n");
}

char dest[32];
snprintf(dest, sizeof(dest), "Langage: %s", a);
printf("%s\n", dest);""",
                    codeOutput = "Chaines identiques\nLangage: python",
                    tip = "Pour lire une ligne complète avec espaces depuis le clavier, utilisez fgets(buf, sizeof(buf), stdin) plutôt que scanf(\"%s\")."
                )
            ),
            keyTakeaways = listOf(
                "strlen() compte les caractères avant '\\0' sans l'inclure",
                "strcmp(a, b) == 0 signifie égalité parfaite des deux chaînes",
                "snprintf() garantit qu'on n'écrira jamais au-delà de la taille du tableau"
            ),
            xpReward = 60
        ),
        LessonContent(
            id = "c_5",
            languageId = LanguageId.C,
            orderIndex = 5,
            title = "Pointeurs et mémoire dynamique",
            summary = "Maîtriser adresses, déréférencement, malloc, calloc, realloc et libération propre avec free.",
            durationMinutes = 15,
            sections = listOf(
                LessonSection(
                    heading = "Adresses (&) et déréférencement (*)",
                    body = "Un pointeur contient l'adresse mémoire d'une autre variable. Passer l'adresse à une fonction lui permet de modifier directement la variable appelante (simulation du passage par référence).",
                    codeSnippet = """void echanger(int *a, int *b) {
    int temp = *a;
    *a = *b;
    *b = temp;
}

int main(void) {
    int x = 10, y = 25;
    echanger(&x, &y);
    printf("x=%d, y=%d\n", x, y);
    return 0;
}""",
                    codeOutput = "x=25, y=10"
                ),
                LessonSection(
                    heading = "Arithmétique de pointeurs",
                    body = "En C, ajouter 1 à un pointeur int * avance de sizeof(int) octets (4 octets en général), pointant ainsi directement sur l'élément suivant d'un tableau.",
                    codeSnippet = """int tab[] = {10, 20, 30};
int *p = tab;
for (int i = 0; i < 3; i++) {
    printf("*(p+%d) = %d\n", i, *(p + i));
}""",
                    codeOutput = "*(p+0) = 10\n*(p+1) = 20\n*(p+2) = 30"
                ),
                LessonSection(
                    heading = "Allouer sur le tas : malloc et free",
                    body = "Lorsque la taille d'un tableau n'est connue qu'à l'exécution, allouez-le sur le tas (heap) avec malloc() ou calloc() (qui initialise à 0). Vérifiez que le retour n'est pas NULL et libérez toujours la mémoire avec free().",
                    codeSnippet = """#include <stdlib.h>

int n = 4;
int *data = calloc(n, sizeof(int));
if (data == NULL) return 1; // Echec allocation

for (int i = 0; i < n; i++) data[i] = (i + 1) * 10;
printf("%d %d\n", data[0], data[3]);

free(data);
data = NULL; // Evite un pointeur pendant (dangling pointer)""",
                    codeOutput = "10 40",
                    tip = "Chaque malloc/calloc doit avoir exactement un free() correspondant : c'est la règle d'or pour éviter les fuites mémoire."
                )
            ),
            keyTakeaways = listOf(
                "Initialisez un pointeur inutilisé à NULL et testez-le avant déréférencement",
                "calloc(n, sizeof(T)) met tous les octets à zéro dès l'allocation",
                "Mettez toujours ptr = NULL juste après free(ptr)"
            ),
            xpReward = 75
        ),
        LessonContent(
            id = "c_6",
            languageId = LanguageId.C,
            orderIndex = 6,
            title = "Structures, enums et fichiers",
            summary = "Modéliser des types complexes avec struct/enum et persister des données sur disque avec FILE*.",
            durationMinutes = 13,
            sections = listOf(
                LessonSection(
                    heading = "struct et typedef",
                    body = "Une struct regroupe plusieurs variables hétérogènes sous un même type logique. Combinée à typedef, elle rend le code clair et expressif. Utilisez . sur une valeur et -> sur un pointeur.",
                    codeSnippet = """typedef enum { DEBUTANT, INTERMEDIAIRE, EXPERT } Niveau;

typedef struct {
    char nom[24];
    int xp;
    Niveau niveau;
} Apprenant;

void ajouterXp(Apprenant *a, int gain) {
    a->xp += gain;
    if (a->xp >= 500) a->niveau = EXPERT;
}

Apprenant u = {"Lina", 450, INTERMEDIAIRE};
ajouterXp(&u, 100);
printf("%s: %d XP (niv=%d)\n", u.nom, u.xp, u.niveau);""",
                    codeOutput = "Lina: 550 XP (niv=2)"
                ),
                LessonSection(
                    heading = "Écrire et lire un fichier texte",
                    body = "fopen ouvre un fichier en mode \"r\" (lecture), \"w\" (écriture/écrasement) ou \"a\" (ajout). Testez toujours que FILE* n'est pas NULL et fermez avec fclose().",
                    codeSnippet = """#include <stdio.h>

FILE *f = fopen("score.txt", "w");
if (f != NULL) {
    fprintf(f, "Lina 550\n");
    fclose(f);
}

f = fopen("score.txt", "r");
if (f != NULL) {
    char ligne[64];
    while (fgets(ligne, sizeof(ligne), f) != NULL) {
        printf("Lu: %s", ligne);
    }
    fclose(f);
}""",
                    codeOutput = "Lu: Lina 550",
                    tip = "Sur des fichiers binaires, utilisez les modes \"rb\" / \"wb\" avec fread() et fwrite()."
                )
            ),
            keyTakeaways = listOf(
                "enum remplace les nombres magiques par des constantes lisibles",
                "ptr->champ est le raccourci propre de (*ptr).champ",
                "Toujours vérifier f != NULL et appeler fclose(f)"
            ),
            xpReward = 70
        )
    )

    val exercises: List<ExerciseItem> = listOf(
        ExerciseItem(
            id = "c_ex_1",
            languageId = LanguageId.C,
            lessonId = "c_1",
            orderIndex = 1,
            title = "Afficher un entier formaté",
            difficulty = "Facile",
            prompt = "Complétez l'appel printf pour afficher la valeur de la variable score avec le bon spécificateur.",
            contextCodeBefore = "#include <stdio.h>\nint main(void) {\n    int score = 95;\n    ",
            contextCodeAfter = "\n    return 0;\n}",
            starterInput = "printf(\"Score: \", score);",
            blankPlaceholder = "printf(\"Score: %d\", score);",
            hint = "Utilisez %d pour un entier signé (int) et terminez par un point-virgule ;",
            acceptedAnswers = listOf(
                "printf(\"Score: %d\", score);",
                "printf(\"Score: %d\\n\", score);"
            ),
            solutionCode = "printf(\"Score: %d\\n\", score);",
            expectedOutput = "Score: 95",
            explanation = "Le spécificateur %d insère la valeur décimale de la variable entière score dans la chaîne."
        ),
        ExerciseItem(
            id = "c_ex_2",
            languageId = LanguageId.C,
            lessonId = "c_2",
            orderIndex = 2,
            title = "Boucle for de 1 à 5",
            difficulty = "Moyen",
            prompt = "Écrivez l'en-tête de la boucle for pour parcourir i de 1 à 5 inclus.",
            contextCodeBefore = "int somme = 0;\n",
            contextCodeAfter = " {\n    somme += i;\n}",
            starterInput = "for (int i = 1; ; i++)",
            blankPlaceholder = "for (int i = 1; i <= 5; i++)",
            hint = "La condition de maintien doit inclure 5 : utilisez i <= 5 ou i < 6.",
            acceptedAnswers = listOf(
                "for (int i = 1; i <= 5; i++)",
                "for (int i = 1; i < 6; i++)",
                "for (int i = 1; i <= 5; ++i)"
            ),
            solutionCode = "for (int i = 1; i <= 5; i++)",
            expectedOutput = "somme = 15",
            explanation = "En démarrant à i = 1 jusqu'à i <= 5, la boucle exécute 5 itérations (1+2+3+4+5 = 15)."
        ),
        ExerciseItem(
            id = "c_ex_3",
            languageId = LanguageId.C,
            lessonId = "c_4",
            orderIndex = 3,
            title = "Comparer deux chaînes en sécurité",
            difficulty = "Moyen",
            prompt = "Remplacez la comparaison d'adresses par la fonction standard de <string.h>.",
            contextCodeBefore = "if (",
            contextCodeAfter = ") {\n    printf(\"Egales\");\n}",
            starterInput = "a == b",
            blankPlaceholder = "strcmp(a, b) == 0",
            hint = "strcmp(a, b) renvoie 0 lorsque les deux chaînes sont identiques.",
            acceptedAnswers = listOf(
                "strcmp(a, b) == 0",
                "strcmp(b, a) == 0",
                "!strcmp(a, b)"
            ),
            solutionCode = "strcmp(a, b) == 0",
            expectedOutput = "Egales",
            explanation = "En C, == compare les adresses des tableaux ; strcmp() compare leur contenu caractère par caractère."
        ),
        ExerciseItem(
            id = "c_ex_4",
            languageId = LanguageId.C,
            lessonId = "c_5",
            orderIndex = 4,
            title = "Passer l'adresse à une fonction",
            difficulty = "Avancé",
            prompt = "Appelez la fonction doubler pour modifier directement la variable x via son adresse.",
            contextCodeBefore = "int x = 10;\n",
            contextCodeAfter = "\nprintf(\"%d\", x);",
            starterInput = "doubler(x);",
            blankPlaceholder = "doubler(&x);",
            hint = "Utilisez l'opérateur d'adresse & devant x.",
            acceptedAnswers = listOf("doubler(&x);"),
            solutionCode = "doubler(&x);",
            expectedOutput = "20",
            explanation = "Comme doubler attend un pointeur int *, il faut lui transmettre l'adresse de x avec &x."
        ),
        ExerciseItem(
            id = "c_ex_5",
            languageId = LanguageId.C,
            lessonId = "c_5",
            orderIndex = 5,
            title = "Libérer un tableau dynamique",
            difficulty = "Avancé",
            prompt = "Libérez proprement la mémoire allouée pour data.",
            contextCodeBefore = "int *data = malloc(10 * sizeof(int));\nif (data == NULL) return 1;\n",
            contextCodeAfter = "\ndata = NULL;",
            starterInput = "",
            blankPlaceholder = "free(data);",
            hint = "Appelez la fonction free() de <stdlib.h>.",
            acceptedAnswers = listOf("free(data);"),
            solutionCode = "free(data);",
            expectedOutput = "Mémoire libérée sans fuite",
            explanation = "free(data) restitue au système le bloc alloué par malloc/calloc."
        )
    )

    val quizzes: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "c_q_1",
            languageId = LanguageId.C,
            prompt = "Quel spécificateur printf affiche un entier de type int ?",
            codeSnippet = "int n = 42;\nprintf(\"Valeur: ___\", n);",
            options = listOf("%s", "%d", "%f", "%c"),
            correctIndex = 1,
            explanation = "%d (decimal) affiche un entier signé int. %f sert aux flottants, %c aux caractères et %s aux chaînes."
        ),
        QuizQuestion(
            id = "c_q_2",
            languageId = LanguageId.C,
            prompt = "Que vaut x après ce code ?",
            codeSnippet = "int x = 5;\nint *p = &x;\n*p = 12;",
            options = listOf("5", "12", "L'adresse de p", "Erreur de compilation"),
            correctIndex = 1,
            explanation = "p contient l'adresse de x. L'affectation *p = 12 modifie directement la valeur stockée à cette adresse."
        ),
        QuizQuestion(
            id = "c_q_3",
            languageId = LanguageId.C,
            prompt = "Quel caractère termine toujours une chaîne C standard ?",
            options = listOf("\\n", "\\t", "\\0", "EOF"),
            correctIndex = 2,
            explanation = "Le caractère nul '\\0' signale la fin de la chaîne aux fonctions comme printf ou strlen."
        ),
        QuizQuestion(
            id = "c_q_4",
            languageId = LanguageId.C,
            prompt = "Quel opérateur permet d'accéder à un champ via un pointeur sur struct ?",
            codeSnippet = "Joueur *ptr = &j;\nprintf(\"%d\", ptr___points);",
            options = listOf(".", "->", "::", "*"),
            correctIndex = 1,
            explanation = "La flèche -> déréférence le pointeur et accède au champ en une seule écriture lisible."
        ),
        QuizQuestion(
            id = "c_q_5",
            languageId = LanguageId.C,
            prompt = "Quelle est la sortie de printf(\"%d\", 7 / 2); ?",
            options = listOf("3.5", "3", "4", "3.0"),
            correctIndex = 1,
            explanation = "Entre deux entiers, l'opérateur / effectue une division entière en C et tronque la partie décimale."
        ),
        QuizQuestion(
            id = "c_q_6",
            languageId = LanguageId.C,
            prompt = "Que retourne strcmp(\"abc\", \"abc\") ?",
            options = listOf("1", "true", "0", "-1"),
            correctIndex = 2,
            explanation = "strcmp renvoie 0 lorsque les deux chaînes sont identiques (différence nulle)."
        ),
        QuizQuestion(
            id = "c_q_7",
            languageId = LanguageId.C,
            prompt = "Quelle fonction alloue de la mémoire dynamique initialisée à zéro ?",
            options = listOf("malloc()", "calloc()", "free()", "sizeof()"),
            correctIndex = 1,
            explanation = "calloc(n, taille) alloue n éléments et garantit leur mise à zéro immédiate."
        ),
        QuizQuestion(
            id = "c_q_8",
            languageId = LanguageId.C,
            prompt = "Quel mode fopen() ouvre un fichier en ajout sans effacer son contenu ?",
            options = listOf("\"w\"", "\"r\"", "\"a\"", "\"x\""),
            correctIndex = 2,
            explanation = "\"a\" (append) écrit à la fin du fichier existant et le crée s'il n'existe pas."
        )
    )
}
