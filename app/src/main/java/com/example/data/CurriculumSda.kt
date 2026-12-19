package com.example.data

object CurriculumSda {
    val lessons: List<LessonContent> = listOf(
        LessonContent(
            id = "sda_1",
            languageId = LanguageId.SDA,
            orderIndex = 1,
            title = "Complexité algorithmique (Big-O) en C",
            summary = "Évaluer le coût en temps et en mémoire pour choisir la structure de données optimale avant de coder.",
            durationMinutes = 11,
            sections = listOf(
                LessonSection(
                    heading = "Ordres de grandeur essentiels",
                    body = "La notation Big-O décrit comment le temps d'exécution évolue quand la taille d'entrée n devient très grande. On ignore les constantes et on ne garde que le terme dominant.",
                    codeSnippet = """// O(1)       : acces tableau tab[i], push/pop sur pile
// O(log n)   : recherche dichotomique, arbre equilibre (AVL)
// O(n)       : parcours lineaire d'une liste ou tableau
// O(n log n) : tri fusion (mergesort), quicksort moyen
// O(n^2)     : doubles boucles imbriquees (a eviter si n > 10^4)""",
                    codeOutput = "100 000 éléments : O(n log n) ~ 17 ms vs O(n²) ~ 10 s",
                    tip = "Pour une recherche répétée sur des données triées, passer de O(n) à O(log n) divise littéralement le temps par des milliers."
                ),
                LessonSection(
                    heading = "Recherche dichotomique O(log n) en C",
                    body = "Sur un tableau trié, chaque comparaison divise par deux l'intervalle restant. Notez le calcul sûr du milieu pour éviter un overflow d'entier.",
                    codeSnippet = """int recherche_binaire(const int tab[], int n, int cible) {
    int gauche = 0, droite = n - 1;
    while (gauche <= droite) {
        int milieu = gauche + (droite - gauche) / 2;
        if (tab[milieu] == cible) return milieu;
        if (tab[milieu] < cible) gauche = milieu + 1;
        else droite = milieu - 1;
    }
    return -1;
}""",
                    codeOutput = "cible=42 dans [4, 12, 23, 42, 77] -> indice 3"
                )
            ),
            keyTakeaways = listOf(
                "Calculez gauche + (droite - gauche) / 2 pour éviter le dépassement int",
                "Comparez toujours coût temporel (CPU) et spatial (RAM)",
                "Deux boucles imbriquées sur n donnent généralement du O(n²)"
            ),
            xpReward = 65
        ),
        LessonContent(
            id = "sda_2",
            languageId = LanguageId.SDA,
            orderIndex = 2,
            title = "Listes chaînées simples et doubles",
            summary = "Maîtriser les nœuds dynamiques, insertions en O(1), listes doublement chaînées et libération sans fuite.",
            durationMinutes = 14,
            sections = listOf(
                LessonSection(
                    heading = "Insertion en tête en O(1)",
                    body = "Contrairement aux tableaux contigus, une liste chaînée relie des blocs dynamiques par pointeurs. Insérer en tête ne déplace aucun élément existant : il suffit de réorienter deux pointeurs.",
                    codeSnippet = """#include <stdlib.h>

typedef struct Noeud {
    int val;
    struct Noeud *suiv;
} Noeud;

void inserer_tete(Noeud **tete, int v) {
    Noeud *nouveau = malloc(sizeof(Noeud));
    if (!nouveau) return;
    nouveau->val = v;
    nouveau->suiv = *tete;
    *tete = nouveau;
}""",
                    codeOutput = "Liste après 10, 20, 30 : 30 -> 20 -> 10 -> NULL",
                    tip = "Le double pointeur Noeud **tete permet de modifier directement l'adresse de la tête de liste dans l'appelant."
                ),
                LessonSection(
                    heading = "Liste doublement chaînée & suppression O(1)",
                    body = "En ajoutant un pointeur prec, on peut parcourir dans les deux sens et supprimer un nœud déjà pointé en temps constant O(1).",
                    codeSnippet = """typedef struct DNoeud {
    int val;
    struct DNoeud *prec;
    struct DNoeud *suiv;
} DNoeud;

void retirer_noeud(DNoeud **tete, DNoeud *cible) {
    if (!cible) return;
    if (cible->prec) cible->prec->suiv = cible->suiv;
    else *tete = cible->suiv;
    if (cible->suiv) cible->suiv->prec = cible->prec;
    free(cible);
}""",
                    codeOutput = "Suppression propre avec mise à jour des voisins"
                ),
                LessonSection(
                    heading = "Libération complète (zéro fuite mémoire)",
                    body = "Sauvegardez toujours le pointeur suivant AVANT d'appeler free(courant), sinon lire courant->suiv provoque un comportement indéfini (use-after-free).",
                    codeSnippet = """void liberer_liste(Noeud **tete) {
    Noeud *cur = *tete;
    while (cur != NULL) {
        Noeud *suivant = cur->suiv;
        free(cur);
        cur = suivant;
    }
    *tete = NULL;
}""",
                    codeOutput = "Tous les nœuds libérés proprement"
                )
            ),
            keyTakeaways = listOf(
                "Insertion/suppression en tête = O(1) ; accès par indice = O(n)",
                "Passer Noeud ** permet à une fonction de mettre à jour la tête",
                "Sauvegardez cur->suiv avant free(cur) lors de la destruction"
            ),
            xpReward = 70
        ),
        LessonContent(
            id = "sda_3",
            languageId = LanguageId.SDA,
            orderIndex = 3,
            title = "Piles (LIFO) et Files (FIFO) en C",
            summary = "Implémenter une pile dynamique et une file circulaire performante en O(1) pour les parcours et analyseurs.",
            durationMinutes = 12,
            sections = listOf(
                LessonSection(
                    heading = "Pile (LIFO — Dernier entré, premier sorti)",
                    body = "La pile gère la récursivité, le bouton Annuler (Undo) et la vérification de parenthèses équilibrées. push et pop s'exécutent en O(1).",
                    codeSnippet = """#define MAX_PILE 64
typedef struct {
    int data[MAX_PILE];
    int sommet; // -1 si vide
} Pile;

int push(Pile *p, int v) {
    if (p->sommet >= MAX_PILE - 1) return 0;
    p->data[++p->sommet] = v;
    return 1;
}
int pop(Pile *p, int *out) {
    if (p->sommet < 0) return 0;
    *out = p->data[p->sommet--];
    return 1;
}""",
                    codeOutput = "push(10), push(20) -> pop() = 20"
                ),
                LessonSection(
                    heading = "File circulaire (FIFO — Premier entré, premier sorti)",
                    body = "En utilisant le modulo % CAPACITE, les indices tete et queue bouclent sans jamais gaspiller d'espace ni décaler le tableau.",
                    codeSnippet = """#define CAP 8
typedef struct {
    int data[CAP];
    int tete, queue, taille;
} File;

int enfiler(File *f, int v) {
    if (f->taille == CAP) return 0;
    f->data[f->queue] = v;
    f->queue = (f->queue + 1) % CAP;
    f->taille++;
    return 1;
}""",
                    codeOutput = "enfiler/defiler en O(1) strict sans malloc",
                    tip = "La file circulaire est idéale pour les tampons temps réel (audio, réseau, microcontrôleurs) et le parcours BFS d'un graphe."
                )
            ),
            keyTakeaways = listOf(
                "Pile = LIFO (DFS, Undo, validation syntaxique)",
                "File = FIFO (BFS, file d'attente, ordonnancement)",
                "(index + 1) % CAP permet de recycler le début du tableau en O(1)"
            ),
            xpReward = 65
        ),
        LessonContent(
            id = "sda_4",
            languageId = LanguageId.SDA,
            orderIndex = 4,
            title = "Arbres binaires & ABR (BST)",
            summary = "Construire un arbre binaire de recherche récursif, maîtriser les 3 parcours DFS et comprendre l'équilibrage AVL.",
            durationMinutes = 14,
            sections = listOf(
                LessonSection(
                    heading = "Propriété d'un ABR (Binary Search Tree)",
                    body = "Pour chaque nœud d'un ABR, toutes les valeurs du sous-arbre gauche sont strictement inférieures et celles du sous-arbre droit sont strictement supérieures. La recherche moyenne est en O(log n).",
                    codeSnippet = """typedef struct NoeudAbr {
    int cle;
    struct NoeudAbr *gauche, *droite;
} NoeudAbr;

NoeudAbr *inserer_abr(NoeudAbr *r, int cle) {
    if (!r) {
        NoeudAbr *n = malloc(sizeof(NoeudAbr));
        n->cle = cle; n->gauche = n->droite = NULL;
        return n;
    }
    if (cle < r->cle) r->gauche = inserer_abr(r->gauche, cle);
    else if (cle > r->cle) r->droite = inserer_abr(r->droite, cle);
    return r;
}""",
                    codeOutput = "Arbre construit en gardant gauche < racine < droite"
                ),
                LessonSection(
                    heading = "Parcours infixe, préfixe et postfixe",
                    body = "Le parcours infixe (Gauche, Racine, Droite) affiche automatiquement les clés d'un ABR dans l'ordre croissant ! Le postfixe (G, D, R) est obligatoire pour libérer la mémoire d'un arbre.",
                    codeSnippet = """void infixe(const NoeudAbr *r) {
    if (!r) return;
    infixe(r->gauche);
    printf("%d ", r->cle);
    infixe(r->droite);
}

void liberer_abr(NoeudAbr *r) {
    if (!r) return;
    liberer_abr(r->gauche);
    liberer_abr(r->droite);
    free(r);
}""",
                    codeOutput = "Infixe : 10 20 30 42 55",
                    tip = "Si l'on insère des nombres déjà triés dans un ABR simple, il dégénère en liste chaînée O(n). Les arbres AVL et Rouge-Noir appliquent des rotations pour garantir O(log n) en permanence."
                )
            ),
            keyTakeaways = listOf(
                "Parcours infixe (G-R-D) d'un ABR = clés triées par ordre croissant",
                "Parcours postfixe (G-D-R) = destruction sûre de l'arbre sans fuite",
                "Sans équilibrage (AVL/Red-Black), un ABR peut dégénérer en O(n)"
            ),
            xpReward = 70
        ),
        LessonContent(
            id = "sda_5",
            languageId = LanguageId.SDA,
            orderIndex = 5,
            title = "Tas (Heap) & Tables de hachage",
            summary = "Implémenter une file de priorité en tableau (Tas-Min/Max) et une table de hachage O(1) avec djb2.",
            durationMinutes = 14,
            sections = listOf(
                LessonSection(
                    heading = "Tas binaire stocké dans un simple tableau",
                    body = "Un tas binaire est un arbre complet stocké sans pointeurs : pour l'indice i, son parent est à (i - 1) / 2, son fils gauche à 2*i + 1 et son fils droit à 2*i + 2.",
                    codeSnippet = """// Tas-Max : parent >= enfants (maximum toujours a tab[0] en O(1))
void tamiser_haut(int heap[], int i) {
    while (i > 0) {
        int parent = (i - 1) / 2;
        if (heap[parent] >= heap[i]) break;
        int tmp = heap[parent];
        heap[parent] = heap[i];
        heap[i] = tmp;
        i = parent;
    }
}""",
                    codeOutput = "Insertion et extraction du max en O(log n) garanti"
                ),
                LessonSection(
                    heading = "Table de hachage & gestion des collisions",
                    body = "Une fonction de hachage (comme djb2) transforme une chaîne en indice de tableau. En cas de collision (deux clés au même indice), le chaînage sépare les éléments via une liste chaînée.",
                    codeSnippet = """unsigned long hash_djb2(const char *str) {
    unsigned long h = 5381;
    int c;
    while ((c = *str++) != 0) {
        h = ((h << 5) + h) + (unsigned char)c; // h * 33 + c
    }
    return h;
}
// Indice : size_t idx = hash_djb2("python") % TAILLE_TABLE;""",
                    codeOutput = "Recherche / insertion moyenne en O(1)",
                    tip = "Surveillez le facteur de charge (nb_elements / taille_table). Au-delà de 0.75, doublez la taille et ré-hachez (rehash) pour rester en O(1)."
                )
            ),
            keyTakeaways = listOf(
                "Dans un tas tableau : parent = (i-1)/2, gauche = 2i+1, droite = 2i+2",
                "Le Tas alimente directement l'algorithme de Dijkstra et le tri par tas",
                "Facteur de charge <= 0.75 + djb2 garantissent une table de hachage rapide"
            ),
            xpReward = 75
        ),
        LessonContent(
            id = "sda_6",
            languageId = LanguageId.SDA,
            orderIndex = 6,
            title = "Graphes : BFS, DFS et Dijkstra",
            summary = "Représenter un graphe par liste d'adjacence et implémenter les parcours classiques et plus courts chemins.",
            durationMinutes = 15,
            sections = listOf(
                LessonSection(
                    heading = "Matrice vs Liste d'adjacence",
                    body = "Une matrice d'adjacence V×V consomme O(V²) en mémoire (adaptée aux graphes denses). Une liste d'adjacence consomme O(V + E) : bien plus efficace pour les réseaux routiers ou sociaux.",
                    codeSnippet = """typedef struct Arete {
    int dest;
    int poids;
    struct Arete *suiv;
} Arete;

typedef struct {
    int nb_sommets;
    Arete **adj; // tableau de listes chainees
} Graphe;""",
                    codeOutput = "Graphe pondéré sparse en mémoire O(V + E)"
                ),
                LessonSection(
                    heading = "DFS (pile/récursion) vs BFS (file)",
                    body = "DFS explore en profondeur (idéal pour détecter un cycle ou faire un tri topologique). BFS explore couche par couche avec une file et garantit le plus court chemin dans un graphe non pondéré.",
                    codeSnippet = """void dfs(const Graphe *g, int u, int visite[]) {
    visite[u] = 1;
    printf("%d ", u);
    for (Arete *a = g->adj[u]; a != NULL; a = a->suiv) {
        if (!visite[a->dest]) {
            dfs(g, a->dest, visite);
        }
    }
}""",
                    codeOutput = "Visite complète en O(V + E)"
                ),
                LessonSection(
                    heading = "Principe de Dijkstra (poids positifs)",
                    body = "Dijkstra initialise dist[src] = 0 et tous les autres à INFINI, puis extrait le sommet non traité de distance minimale et relâche ses arêtes sortantes.",
                    codeSnippet = """// Relaxation d'une arete (u -> v) de poids w :
if (dist[u] + w < dist[v]) {
    dist[v] = dist[u] + w;
    parent[v] = u;
    // Avec un Tas-Min : complexite globale O((V + E) log V)
}""",
                    codeOutput = "Plus court chemin garanti pour tous poids w >= 0",
                    tip = "Si votre graphe contient des poids négatifs, Dijkstra ne s'applique plus : utilisez Bellman-Ford."
                )
            ),
            keyTakeaways = listOf(
                "Liste d'adjacence = O(V + E), recommandée pour la majorité des graphes",
                "BFS trouve le plus court chemin sans poids ; DFS détecte cycles & composantes",
                "Dijkstra exige impérativement des poids positifs ou nuls"
            ),
            xpReward = 75
        )
    )

    val exercises: List<ExerciseItem> = listOf(
        ExerciseItem(
            id = "sda_ex_1",
            languageId = LanguageId.SDA,
            lessonId = "sda_1",
            orderIndex = 1,
            title = "Milieu sûr en dichotomie",
            difficulty = "Facile",
            prompt = "Complétez le calcul de l'indice milieu sans risque de dépassement entier.",
            contextCodeBefore = "int gauche = 0, droite = n - 1;\nint milieu = ",
            contextCodeAfter = ";",
            starterInput = "(gauche + droite) / 2",
            blankPlaceholder = "gauche + (droite - gauche) / 2",
            hint = "Partez de gauche et ajoutez la moitié de l'écart (droite - gauche).",
            acceptedAnswers = listOf(
                "gauche + (droite - gauche) / 2",
                "gauche+(droite-gauche)/2"
            ),
            solutionCode = "gauche + (droite - gauche) / 2",
            expectedOutput = "Indice médian immunisé contre l'overflow",
            explanation = "Si gauche et droite sont proches de INT_MAX, gauche + droite déborde alors que gauche + (droite - gauche) / 2 reste exact."
        ),
        ExerciseItem(
            id = "sda_ex_2",
            languageId = LanguageId.SDA,
            lessonId = "sda_2",
            orderIndex = 2,
            title = "Relier un nœud en tête de liste",
            difficulty = "Moyen",
            prompt = "Faites pointer nouveau->suiv vers l'ancienne tête avant de mettre *tete à jour.",
            contextCodeBefore = "nouveau->val = v;\n",
            contextCodeAfter = "\n*tete = nouveau;",
            starterInput = "nouveau->suiv = ",
            blankPlaceholder = "nouveau->suiv = *tete;",
            hint = "Comme tete est un double pointeur Noeud **, l'ancienne adresse est *tete.",
            acceptedAnswers = listOf("nouveau->suiv = *tete;"),
            solutionCode = "nouveau->suiv = *tete;",
            expectedOutput = "Insertion O(1) en tête sans perte de la liste",
            explanation = "On chaînerait une boucle ou perdrait toute la liste si on oubliait *tete avant de réaffecter *tete = nouveau."
        ),
        ExerciseItem(
            id = "sda_ex_3",
            languageId = LanguageId.SDA,
            lessonId = "sda_3",
            orderIndex = 3,
            title = "Avancer dans une file circulaire",
            difficulty = "Moyen",
            prompt = "Mettez à jour l'indice f->queue pour qu'il reboucle proprement modulo CAP.",
            contextCodeBefore = "f->data[f->queue] = v;\n",
            contextCodeAfter = "\nf->taille++;",
            starterInput = "f->queue = ",
            blankPlaceholder = "f->queue = (f->queue + 1) % CAP;",
            hint = "Incrémentez f->queue puis appliquez % CAP.",
            acceptedAnswers = listOf(
                "f->queue = (f->queue + 1) % CAP;",
                "f->queue=(f->queue+1)%CAP;"
            ),
            solutionCode = "f->queue = (f->queue + 1) % CAP;",
            expectedOutput = "File circulaire en O(1)",
            explanation = "Le modulo % CAP ramène automatiquement l'indice à 0 dès qu'il atteint CAP."
        ),
        ExerciseItem(
            id = "sda_ex_4",
            languageId = LanguageId.SDA,
            lessonId = "sda_5",
            orderIndex = 4,
            title = "Indice du parent dans un tas",
            difficulty = "Moyen",
            prompt = "Calculez l'indice du nœud parent d'un élément situé à l'indice i dans un tas binaire (base 0).",
            contextCodeBefore = "while (i > 0) {\n    int parent = ",
            contextCodeAfter = ";\n    if (heap[parent] >= heap[i]) break;",
            starterInput = "i / 2",
            blankPlaceholder = "(i - 1) / 2",
            hint = "En indexation commençant à 0, retirez 1 avant de diviser par 2.",
            acceptedAnswers = listOf("(i - 1) / 2", "(i-1)/2"),
            solutionCode = "(i - 1) / 2",
            expectedOutput = "Enfant 1 ou 2 -> parent 0",
            explanation = "En base 0, les enfants de 0 sont 1 et 2 : (1-1)/2 = 0 et (2-1)/2 = 0 en division entière."
        ),
        ExerciseItem(
            id = "sda_ex_5",
            languageId = LanguageId.SDA,
            lessonId = "sda_6",
            orderIndex = 5,
            title = "Condition de relaxation Dijkstra",
            difficulty = "Avancé",
            prompt = "Écrivez la condition vérifiant si passer par u réduit la distance actuelle vers v (poids w).",
            contextCodeBefore = "if (",
            contextCodeAfter = ") {\n    dist[v] = dist[u] + w;\n}",
            starterInput = "dist[u] < dist[v]",
            blankPlaceholder = "dist[u] + w < dist[v]",
            hint = "Comparez le coût du nouveau chemin (dist[u] + w) à dist[v].",
            acceptedAnswers = listOf(
                "dist[u] + w < dist[v]",
                "dist[v] > dist[u] + w"
            ),
            solutionCode = "dist[u] + w < dist[v]",
            expectedOutput = "Mise à jour du plus court chemin vers v",
            explanation = "Si le chemin passant par u puis l'arête de poids w est plus court, on actualise dist[v]."
        )
    )

    val quizzes: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "sda_q_1",
            languageId = LanguageId.SDA,
            prompt = "Quelle est la complexité d'une recherche dichotomique sur un tableau trié ?",
            options = listOf("O(1)", "O(log n)", "O(n)", "O(n log n)"),
            correctIndex = 1,
            explanation = "Chaque comparaison élimine la moitié des éléments restants : O(log n)."
        ),
        QuizQuestion(
            id = "sda_q_2",
            languageId = LanguageId.SDA,
            prompt = "Quel parcours d'un ABR affiche les clés dans l'ordre croissant ?",
            options = listOf("Préfixe (R-G-D)", "Infixe (G-R-D)", "Postfixe (G-D-R)", "Aléatoire"),
            correctIndex = 1,
            explanation = "Le parcours infixe visite d'abord les clés plus petites (gauche), puis la racine, puis les plus grandes (droite)."
        ),
        QuizQuestion(
            id = "sda_q_3",
            languageId = LanguageId.SDA,
            prompt = "Quel parcours est obligatoire pour libérer (free) un arbre binaire sans fuite ?",
            options = listOf("Préfixe", "Infixe", "Postfixe", "En largeur"),
            correctIndex = 2,
            explanation = "En postfixe, on libère d'abord les deux sous-arbres enfants avant de libérer le nœud parent."
        ),
        QuizQuestion(
            id = "sda_q_4",
            languageId = LanguageId.SDA,
            prompt = "Quelle structure respecte la règle FIFO (Premier entré, premier sorti) ?",
            options = listOf("Pile (Stack)", "File (Queue)", "ABR", "Tas-Max"),
            correctIndex = 1,
            explanation = "Une file traite les éléments dans leur ordre exact d'arrivée."
        ),
        QuizQuestion(
            id = "sda_q_5",
            languageId = LanguageId.SDA,
            prompt = "Dans un tas binaire indexé à 0, quel est l'indice du fils gauche de i ?",
            options = listOf("i + 1", "2 * i", "2 * i + 1", "(i - 1) / 2"),
            correctIndex = 2,
            explanation = "Le fils gauche est à 2*i + 1 et le fils droit à 2*i + 2."
        ),
        QuizQuestion(
            id = "sda_q_6",
            languageId = LanguageId.SDA,
            prompt = "Quel est le rôle principal de l'arbre AVL par rapport à un ABR simple ?",
            options = listOf("Supprimer les pointeurs", "Rester équilibré pour garantir O(log n)", "Stocker des chaînes uniquement", "Remplacer malloc"),
            correctIndex = 1,
            explanation = "Les rotations AVL empêchent l'arbre de dégénérer en liste chaînée O(n)."
        ),
        QuizQuestion(
            id = "sda_q_7",
            languageId = LanguageId.SDA,
            prompt = "Quelle structure permet de trouver le plus court chemin dans un graphe non pondéré ?",
            options = listOf("DFS avec une pile", "BFS avec une file", "Tri rapide", "Tableau simple"),
            correctIndex = 1,
            explanation = "BFS explore les sommets par distance croissante en nombre d'arêtes."
        ),
        QuizQuestion(
            id = "sda_q_8",
            languageId = LanguageId.SDA,
            prompt = "Quelle contrainte doit satisfaire un graphe pour appliquer Dijkstra ?",
            options = listOf("Être un arbre", "Avoir des poids positifs ou nuls", "Avoir un nombre pair de sommets", "Être complet"),
            correctIndex = 1,
            explanation = "Les arêtes négatives invalident l'hypothèse gloutonne de Dijkstra (utilisez Bellman-Ford dans ce cas)."
        )
    )
}
