# Budget Tracker Java

Dans le cadre de ce TP, j'ai voulu créer un petit outil en ligne de commande pour suivre mes dépenses mensuelles sans passer immédiatement par un tableur. L'idée de départ était simple : pouvoir noter ce qui sort chaque mois, garder un œil sur l'épargne et savoir combien il reste réellement à vivre avant la fin du mois.

Au fil de l'avancement, j'ai structuré le projet en plusieurs briques afin de séparer les données du calcul. D'abord, la classe `Depense` représente une opération avec son mois, sa catégorie, un libellé et son montant. Ensuite, `GestionnaireBudget` centralise la logique : il calcule le total du mois, regroupe les dépenses par catégorie, estime le reste à vivre journalier et mesure la progression vers l'objectif d'épargne. Par ailleurs, j'ai ajouté un menu interactif dans `Main` pour saisir les opérations au clavier tout en filtrant les montants invalides, puis j'ai prévu un export CSV pour réutiliser les données ailleurs. Enfin, comme je voulais vérifier que les calculs tenaient la route avant le rendu, j'ai écrit une petite classe de vérification `TestBudget`.

Pour réaliser l'ensemble, je me suis appuyé sur Java (avec le JDK fourni par Apache NetBeans) pour le code, et sur Git / GitHub pour suivre chaque étape de développement à travers des commits réguliers.

Pour lancer le programme, il suffit d'ouvrir les fichiers de `src/` dans NetBeans ou de les compiler en ligne de commande avec le JDK avant d'exécuter `Main` (ou `TestBudget` pour rejouer les vérifications).
