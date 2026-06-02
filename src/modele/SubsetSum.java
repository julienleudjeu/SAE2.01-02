package modele;

import java.util.ArrayList;
import java.util.List;

public class SubsetSum {

    public static void backtrack(int[] ensemble, int index, int somme, int cible,
                          List<Integer> courant, List<List<Integer>> solutions) {

        // Cas de base : solution trouvée
        if (somme == cible) {
            solutions.add(new ArrayList<>(courant));
            return;
        }

        // Élagage : inutile d'aller plus loin
        if (somme > cible || index == ensemble.length) return;

        // Choix 1 : on PREND l'élément courant
        courant.add(ensemble[index]);
        backtrack(ensemble, index + 1, somme + ensemble[index], cible, courant, solutions);
        courant.remove(courant.size() - 1); // voici la ligne qui permet de revenir en arrière

        // Choix 2 : on NE PREND PAS l'élément courant
        backtrack(ensemble, index + 1, somme, cible, courant, solutions);

    }
}
