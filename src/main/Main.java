package main;

import java.util.ArrayList;
import java.util.List;

import static modele.SubsetSum.backtrack;

public class Main {
    public static void main(String[] args) {
        int[] ensemble = {1,2,5,6,7,8,6,3,4}; // Voici l'ensemble de test que nous avons choisi
        int cible = 12;
        List<List<Integer>> solutions = new ArrayList<>();
        backtrack(ensemble, 0, 0, cible, new ArrayList<>(), solutions);
        System.out.println(solutions); // [[3,1,2], [1,5], [2,4]]
    }
}