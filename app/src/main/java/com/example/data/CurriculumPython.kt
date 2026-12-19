package com.example.data

object CurriculumPython {
    val lessons: List<LessonContent> = listOf(
        LessonContent(
            id = "py_1",
            languageId = LanguageId.PYTHON,
            orderIndex = 1,
            title = "Variables, types dynamiques et f-strings",
            summary = "Prendre en main la syntaxe claire de Python, ses types natifs, les conversions et l'affichage formaté.",
            durationMinutes = 10,
            sections = listOf(
                LessonSection(
                    heading = "Déclaration sans verbosité",
                    body = "Python déduit le type automatiquement à l'affectation. Les noms de variables utilisent le snake_case. L'indentation (4 espaces) remplace les accolades pour délimiter les blocs.",
                    codeSnippet = """nom = "Sami"
age = 22
score = 94.5
actif = True
rien = None

print(type(nom), type(age), type(actif))
print(f"{nom} ({age} ans) -> {score:.1f}%")""",
                    codeOutput = "<class 'str'> <class 'int'> <class 'bool'>\nSami (22 ans) -> 94.5%",
                    tip = "Vous pouvez ajouter des annotations de type optionnelles (ex: age: int = 22) pour documenter et fiabiliser votre code."
                ),
                LessonSection(
                    heading = "Entrées utilisateur et conversions",
                    body = "input() retourne toujours une chaîne de caractères (str). Convertissez explicitement avec int(), float() ou str() avant de faire des calculs.",
                    codeSnippet = """brut = "42"
entier = int(brut)
print(entier + 8)
print(f"{1234567:,}".replace(",", " "))""",
                    codeOutput = "50\n1 234 567"
                ),
                LessonSection(
                    heading = "Méthodes essentielles sur les chaînes",
                    body = "Les chaînes sont immuables : chaque méthode retourne une nouvelle chaîne. .strip(), .lower(), .split() et .join() couvrent la majorité des traitements texte.",
                    codeSnippet = """ligne = "  C, Python, PHP, Java  "
propre = [x.strip().upper() for x in ligne.split(",")]
print(" | ".join(propre))""",
                    codeOutput = "C | PYTHON | PHP | JAVA"
                )
            ),
            keyTakeaways = listOf(
                "Utilisez toujours 4 espaces pour indenter vos blocs",
                "f\"...{var:.2f}...\" est le formatage le plus lisible et rapide",
                "input() renvoie une str : convertissez avec int() ou float() si besoin"
            ),
            xpReward = 60
        ),
        LessonContent(
            id = "py_2",
            languageId = LanguageId.PYTHON,
            orderIndex = 2,
            title = "Conditions et boucles pythoniques",
            summary = "Écrire une logique claire avec if/elif/else, match/case, for, range, enumerate et zip.",
            durationMinutes = 11,
            sections = listOf(
                LessonSection(
                    heading = "Comparaisons chaînées et opérateurs logiques",
                    body = "Python permet d'écrire des encadrements mathématiques naturels comme 10 <= x <= 20 et utilise and, or, not en toutes lettres.",
                    codeSnippet = """note = 15
if 16 <= note <= 20:
    mention = "Tres bien"
elif 12 <= note < 16:
    mention = "Bien"
else:
    mention = "A renforcer"
print(mention)""",
                    codeOutput = "Bien"
                ),
                LessonSection(
                    heading = "Itérer avec enumerate() et zip()",
                    body = "Évitez range(len(liste)) ! enumerate() donne indice + valeur, tandis que zip() parcourt plusieurs séquences en parallèle.",
                    codeSnippet = """langs = ["C", "Python", "JS"]
scores = [85, 96, 91]

for rang, (lang, score) in enumerate(zip(langs, scores), start=1):
    print(f"#{rang} {lang}: {score}%")""",
                    codeOutput = "#1 C: 85%\n#2 Python: 96%\n#3 JS: 91%",
                    tip = "Les valeurs « falsy » (0, \"\", [], {}, None, False) s'évaluent directement à faux dans un if."
                ),
                LessonSection(
                    heading = "match / case (Python 3.10+)",
                    body = "Le pattern matching structurel remplace élégamment les longues chaînes if/elif lorsqu'on teste plusieurs cas précis.",
                    codeSnippet = """commande = "start"
match commande:
    case "start":
        print("Demarrage...")
    case "stop":
        print("Arret")
    case _:
        print("Commande inconnue")""",
                    codeOutput = "Demarrage..."
                )
            ),
            keyTakeaways = listOf(
                "10 <= x <= 20 est parfaitement valide en Python",
                "enumerate() et zip() rendent les boucles beaucoup plus lisibles",
                "case _: joue le rôle du cas par défaut dans un match"
            ),
            xpReward = 60
        ),
        LessonContent(
            id = "py_3",
            languageId = LanguageId.PYTHON,
            orderIndex = 3,
            title = "Listes, tuples, sets et dictionnaires",
            summary = "Choisir la bonne structure de données et maîtriser le slicing avancé.",
            durationMinutes = 12,
            sections = listOf(
                LessonSection(
                    heading = "Listes modifiables et slicing avancé",
                    body = "Une liste accepte tout type d'élément et expose des méthodes rapides (.append, .pop, .sort). Le slicing [debut:fin:pas] extrait ou inverse en une expression.",
                    codeSnippet = """langs = ["C", "Python", "PHP", "Java", "JS"]
print(langs[1:4])
print(langs[-1])
print(langs[::-1]) # Inversion instantanee""",
                    codeOutput = "['Python', 'PHP', 'Java']\nJS\n['JS', 'Java', 'PHP', 'Python', 'C']"
                ),
                LessonSection(
                    heading = "Tuples (immuables) et Sets (uniques)",
                    body = "Les tuples protègent une séquence fixe (ex: coordonnées GPS) et se dépaquettent facilement. Les sets éliminent automatiquement les doublons et testent l'appartenance (in) en temps quasi constant O(1).",
                    codeSnippet = """point = (48.85, 2.35)
lat, lon = point

tags = {"python", "web", "python", "data"}
print(tags, "web" in tags)
print({"a", "b"} | {"b", "c"}) # Union""",
                    codeOutput = "{'python', 'web', 'data'} True\n{'a', 'b', 'c'}"
                ),
                LessonSection(
                    heading = "Dictionnaires clé-valeur",
                    body = "Les dicts associent des clés hachables à des valeurs. Utilisez .get(cle, defaut) pour lire sans KeyError et .items() pour parcourir clés et valeurs.",
                    codeSnippet = """profil = {"nom": "Maya", "xp": 340}
profil["niveau"] = 3
print("Bonus:", profil.get("bonus", 0))
for k, v in profil.items():
    print(f"{k} -> {v}")""",
                    codeOutput = "Bonus: 0\nnom -> Maya\nxp -> 340\nniveau -> 3",
                    tip = "Attention à la copie : b = a copie la référence ! Utilisez a.copy() pour obtenir une nouvelle liste ou un nouveau dict."
                )
            ),
            keyTakeaways = listOf(
                "Liste [] = ordonnée/modifiable | Tuple () = fixe | Set {} = unique",
                "x in mon_set est extrêmement plus rapide que sur une grande liste",
                "d.get(cle, valeur) évite les exceptions KeyError"
            ),
            xpReward = 65
        ),
        LessonContent(
            id = "py_4",
            languageId = LanguageId.PYTHON,
            orderIndex = 4,
            title = "Compréhensions, fonctions et lambdas",
            summary = "Factoriser avec def, *args/**kwargs, retours multiples et expressions fonctionnelles.",
            durationMinutes = 12,
            sections = listOf(
                LessonSection(
                    heading = "Compréhensions de listes et dictionnaires",
                    body = "Transformez et filtrez une collection de manière concise et très performante.",
                    codeSnippet = """nums = [1, 2, 3, 4, 5, 6]
carres_pairs = [n * n for n in nums if n % 2 == 0]
table = {n: n * 10 for n in range(1, 4)}
print(carres_pairs)
print(table)""",
                    codeOutput = "[4, 16, 36]\n{1: 10, 2: 20, 3: 30}"
                ),
                LessonSection(
                    heading = "Fonctions flexibles (*args, **kwargs)",
                    body = "Définissez des valeurs par défaut, retournez plusieurs valeurs en tuple, et acceptez un nombre variable d'arguments positionnels ou nommés.",
                    codeSnippet = """def resume(titre, *scores, unite="pts"):
    moy = sum(scores) / len(scores) if scores else 0
    return f"{titre}: moy={moy:.1f} {unite}"

print(resume("Python", 14, 18, 16))
print(resume("JS", 90, 95, unite="%"))""",
                    codeOutput = "Python: moy=16.0 pts\nJS: moy=92.5 %",
                    tip = "N'utilisez jamais une liste [] comme valeur par défaut d'un paramètre (ex: def f(items=[]) crée un bug partagé). Utilisez None puis items = items or []."
                ),
                LessonSection(
                    heading = "Fonctions lambda et tri personnalisé",
                    body = "Une lambda est une petite fonction anonyme, très pratique avec le paramètre key= de sorted().",
                    codeSnippet = """etudiants = [("Lina", 17), ("Karim", 14), ("Emma", 19)]
classement = sorted(etudiants, key=lambda e: e[1], reverse=True)
print(classement)""",
                    codeOutput = "[('Emma', 19), ('Lina', 17), ('Karim', 14)]"
                )
            ),
            keyTakeaways = listOf(
                "def f(a=None): évite le piège des paramètres par défaut mutables",
                "sorted(liste, key=lambda x: ...) trie sans modifier l'original",
                "Les compréhensions remplacent élégamment les boucles map/filter simples"
            ),
            xpReward = 65
        ),
        LessonContent(
            id = "py_5",
            languageId = LanguageId.PYTHON,
            orderIndex = 5,
            title = "POO, héritage et @dataclass",
            summary = "Construire des modèles propres avec classes, méthodes spéciales et dataclasses modernes.",
            durationMinutes = 13,
            sections = listOf(
                LessonSection(
                    heading = "Classes, __init__ et héritage",
                    body = "self désigne l'instance courante. super() permet à une sous-classe de réutiliser le constructeur ou les méthodes de sa classe parente.",
                    codeSnippet = """class Langage:
    def __init__(self, nom, annee):
        self.nom = nom
        self.annee = annee

    def decrire(self):
        return f"{self.nom} ({self.annee})"

class LangageWeb(Langage):
    def __init__(self, nom, annee, role):
        super().__init__(nom, annee)
        self.role = role

    def decrire(self):
        return f"{super().decrire()} - {self.role}"

print(LangageWeb("PHP", 1995, "Back-end").decrire())""",
                    codeOutput = "PHP (1995) - Back-end"
                ),
                LessonSection(
                    heading = "Accélérer avec @dataclass",
                    body = "Le décorateur @dataclass génère automatiquement __init__, __repr__ et __eq__ pour vos classes orientées données.",
                    codeSnippet = """from dataclasses import dataclass

@dataclass
class Cours:
    titre: str
    duree_min: int
    xp: int = 50

c = Cours("Python Pro", 70)
print(c)
print(c == Cours("Python Pro", 70))""",
                    codeOutput = "Cours(titre='Python Pro', duree_min=70, xp=50)\nTrue",
                    tip = "Les dataclasses simplifient grandement la modélisation et évitent les erreurs d'oubli dans __init__."
                )
            ),
            keyTakeaways = listOf(
                "super().__init__(...) appelle le constructeur de la classe parente",
                "@dataclass supprime tout le code répétitif des classes de données",
                "Implémentez __str__ ou __repr__ pour des affichages de débogage lisibles"
            ),
            xpReward = 70
        ),
        LessonContent(
            id = "py_6",
            languageId = LanguageId.PYTHON,
            orderIndex = 6,
            title = "Exceptions, fichiers et JSON",
            summary = "Rendre vos scripts robustes face aux erreurs, lire/écrire sur disque et sérialiser en JSON.",
            durationMinutes = 12,
            sections = listOf(
                LessonSection(
                    heading = "Gérer les exceptions proprement",
                    body = "Encadrez les opérations risquées dans try / except en ciblant une exception précise. else s'exécute s'il n'y a pas d'erreur et finally s'exécute toujours.",
                    codeSnippet = """def diviser(a, b):
    try:
        res = a / b
    except ZeroDivisionError:
        return "Erreur : division par zero"
    else:
        return f"Resultat: {res:.2f}"

print(diviser(10, 4))
print(diviser(5, 0))""",
                    codeOutput = "Resultat: 2.50\nErreur : division par zero"
                ),
                LessonSection(
                    heading = "Context manager (with) et module json",
                    body = "with open(...) ferme automatiquement le fichier même en cas d'exception. Le module standard json convertit dictionnaires et listes en texte JSON et inversement.",
                    codeSnippet = """import json

profil = {"nom": "Alex", "xp": 420, "langs": ["C", "Python"]}
texte = json.dumps(profil, ensure_ascii=False, indent=2)
copie = json.loads(texte)
print(copie["langs"])

# Avec un fichier local :
# with open("profil.json", "w", encoding="utf-8") as f:
#     json.dump(profil, f, ensure_ascii=False)""",
                    codeOutput = "['C', 'Python']",
                    tip = "Précisez toujours encoding=\"utf-8\" lors de l'ouverture d'un fichier texte pour éviter les problèmes d'accents."
                )
            ),
            keyTakeaways = listOf(
                "Ne capturez jamais except: nu ; ciblez ValueError, KeyError, ZeroDivisionError...",
                "Utilisez toujours with open(..., encoding=\"utf-8\")",
                "json.dumps/loads gèrent la conversion mémoire ; dump/load gèrent les fichiers"
            ),
            xpReward = 70
        )
    )

    val exercises: List<ExerciseItem> = listOf(
        ExerciseItem(
            id = "py_ex_1",
            languageId = LanguageId.PYTHON,
            lessonId = "py_1",
            orderIndex = 1,
            title = "Écrire une f-string",
            difficulty = "Facile",
            prompt = "Affichez le texte « Bonjour Lina » en utilisant une f-string avec la variable nom.",
            contextCodeBefore = "nom = \"Lina\"\n",
            contextCodeAfter = "",
            starterInput = "print(\"Bonjour {nom}\")",
            blankPlaceholder = "print(f\"Bonjour {nom}\")",
            hint = "Ajoutez la lettre f juste avant les guillemets ouvrants.",
            acceptedAnswers = listOf(
                "print(f\"Bonjour {nom}\")",
                "print(f'Bonjour {nom}')"
            ),
            solutionCode = "print(f\"Bonjour {nom}\")",
            expectedOutput = "Bonjour Lina",
            explanation = "Sans le préfixe f, Python affiche littéralement {nom}. Avec f, l'expression est évaluée."
        ),
        ExerciseItem(
            id = "py_ex_2",
            languageId = LanguageId.PYTHON,
            lessonId = "py_3",
            orderIndex = 2,
            title = "Lire une clé en sécurité",
            difficulty = "Facile",
            prompt = "Récupérez la valeur associée à la clé \"xp\" dans le dictionnaire user avec 0 comme valeur par défaut.",
            contextCodeBefore = "user = {\"nom\": \"Alex\"}\n",
            contextCodeAfter = "\nprint(xp)",
            starterInput = "xp = user.get()",
            blankPlaceholder = "xp = user.get(\"xp\", 0)",
            hint = "La méthode .get(cle, defaut) évite une erreur si la clé manque.",
            acceptedAnswers = listOf(
                "xp = user.get(\"xp\", 0)",
                "xp = user.get('xp', 0)"
            ),
            solutionCode = "xp = user.get(\"xp\", 0)",
            expectedOutput = "0",
            explanation = "user.get(\"xp\", 0) renvoie 0 car la clé n'est pas présente dans user."
        ),
        ExerciseItem(
            id = "py_ex_3",
            languageId = LanguageId.PYTHON,
            lessonId = "py_4",
            orderIndex = 3,
            title = "Compréhension de liste",
            difficulty = "Moyen",
            prompt = "Créez une liste doubles contenant chaque nombre de nums multiplié par 2.",
            contextCodeBefore = "nums = [1, 2, 3, 4]\n",
            contextCodeAfter = "\nprint(doubles)",
            starterInput = "doubles = [ for n in nums]",
            blankPlaceholder = "doubles = [n * 2 for n in nums]",
            hint = "Placez l'expression n * 2 avant for n in nums.",
            acceptedAnswers = listOf(
                "doubles = [n * 2 for n in nums]",
                "doubles = [2 * n for n in nums]",
                "doubles=[n*2 for n in nums]"
            ),
            solutionCode = "doubles = [n * 2 for n in nums]",
            expectedOutput = "[2, 4, 6, 8]",
            explanation = "Une compréhension parcourt chaque élément n de nums et collecte n * 2 dans une nouvelle liste."
        ),
        ExerciseItem(
            id = "py_ex_4",
            languageId = LanguageId.PYTHON,
            lessonId = "py_3",
            orderIndex = 4,
            title = "Inverser une chaîne avec slicing",
            difficulty = "Moyen",
            prompt = "Affectez à inv la chaîne mot inversée grâce au slicing.",
            contextCodeBefore = "mot = \"code\"\n",
            contextCodeAfter = "\nprint(inv)",
            starterInput = "inv = mot[]",
            blankPlaceholder = "inv = mot[::-1]",
            hint = "Un pas de -1 ([::-1]) parcourt la séquence à l'envers.",
            acceptedAnswers = listOf("inv = mot[::-1]", "inv=mot[::-1]"),
            solutionCode = "inv = mot[::-1]",
            expectedOutput = "edoc",
            explanation = "Le slicing [::-1] parcourt toute la chaîne de la fin vers le début."
        ),
        ExerciseItem(
            id = "py_ex_5",
            languageId = LanguageId.PYTHON,
            lessonId = "py_6",
            orderIndex = 5,
            title = "Désérialiser un JSON",
            difficulty = "Avancé",
            prompt = "Convertissez la chaîne JSON raw en dictionnaire Python dans la variable data.",
            contextCodeBefore = "import json\nraw = '{\"ok\": true}'\n",
            contextCodeAfter = "\nprint(data[\"ok\"])",
            starterInput = "data = json.",
            blankPlaceholder = "data = json.loads(raw)",
            hint = "json.loads() (load string) lit depuis une chaîne de caractères.",
            acceptedAnswers = listOf("data = json.loads(raw)", "data=json.loads(raw)"),
            solutionCode = "data = json.loads(raw)",
            expectedOutput = "True",
            explanation = "json.loads() transforme une chaîne JSON en objets Python natifs (dict, list, bool...)."
        )
    )

    val quizzes: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "py_q_1",
            languageId = LanguageId.PYTHON,
            prompt = "Que retourne [10, 20, 30, 40][1:3] ?",
            options = listOf("[10, 20, 30]", "[20, 30]", "[20, 30, 40]", "[10, 20]"),
            correctIndex = 1,
            explanation = "En slicing Python, l'indice de début (1) est inclus et l'indice de fin (3) est exclu."
        ),
        QuizQuestion(
            id = "py_q_2",
            languageId = LanguageId.PYTHON,
            prompt = "Quel mot-clé définit une fonction en Python ?",
            options = listOf("func", "function", "def", "fn"),
            correctIndex = 2,
            explanation = "Le mot-clé def introduit la définition d'une fonction suivie de son nom et de deux-points."
        ),
        QuizQuestion(
            id = "py_q_3",
            languageId = LanguageId.PYTHON,
            prompt = "Que produit cette expression ?",
            codeSnippet = "len([x for x in range(6) if x % 2 == 0])",
            options = listOf("2", "3", "4", "6"),
            correctIndex = 1,
            explanation = "range(6) produit 0,1,2,3,4,5. Les nombres pairs sont 0, 2 et 4, soit 3 éléments."
        ),
        QuizQuestion(
            id = "py_q_4",
            languageId = LanguageId.PYTHON,
            prompt = "Comment accéder proprement au dernier élément d'une liste items ?",
            options = listOf("items[last]", "items[-1]", "items[items.len]", "items.last()"),
            correctIndex = 1,
            explanation = "Les indices négatifs comptent depuis la fin : -1 désigne toujours le dernier élément."
        ),
        QuizQuestion(
            id = "py_q_5",
            languageId = LanguageId.PYTHON,
            prompt = "Quelle méthode spéciale joue le rôle de constructeur d'une classe ?",
            options = listOf("__new__", "__start__", "__init__", "constructor"),
            correctIndex = 2,
            explanation = "__init__(self, ...) est appelée automatiquement lors de l'instanciation pour initialiser les attributs."
        ),
        QuizQuestion(
            id = "py_q_6",
            languageId = LanguageId.PYTHON,
            prompt = "Quelle structure élimine automatiquement les doublons ?",
            options = listOf("list", "tuple", "set", "str"),
            correctIndex = 2,
            explanation = "Un set ne contient que des éléments uniques et optimise fortement le test d'appartenance (in)."
        ),
        QuizQuestion(
            id = "py_q_7",
            languageId = LanguageId.PYTHON,
            prompt = "Pourquoi préférer with open(...) as f: ?",
            options = listOf("Il accélère la lecture", "Il ferme automatiquement le fichier", "Il compresse le fichier", "Il évite UTF-8"),
            correctIndex = 1,
            explanation = "Le context manager garantit la fermeture propre du fichier même lorsqu'une exception survient."
        ),
        QuizQuestion(
            id = "py_q_8",
            languageId = LanguageId.PYTHON,
            prompt = "Quel décorateur génère automatiquement __init__, __repr__ et __eq__ ?",
            options = listOf("@property", "@dataclass", "@staticmethod", "@override"),
            correctIndex = 1,
            explanation = "@dataclass (du module dataclasses) allège considérablement l'écriture des classes de données."
        )
    )
}
