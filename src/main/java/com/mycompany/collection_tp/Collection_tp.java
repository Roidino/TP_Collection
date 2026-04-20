/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.collection_tp;

import java.util.*;
/**
 *
 * @author Savastano
 */
public class Collection_tp {

    public static void main(String[] args) {

        String[] articles = {"pain", "lait", "oeufs", "lait", "eau", "pain", "beurre"};

        // Partie 1 : ArrayList

        List<String> liste = new ArrayList<>();
        liste.addAll(Arrays.asList(articles));

        System.out.println("Taille : " + liste.size());

        liste.remove("lait");
        System.out.println("Après suppression du 1er lait : " + liste);

        //Partie 2 : HashSet

        Set<String> uniques = new HashSet<>(liste);
        System.out.println("Articles sans doublons : " + uniques);

        System.out.println("'esu' est il présent ? " + uniques.contains("eau"));

        //Partie 3 : HashMap

        Map<String, Integer> compteur = new HashMap<>();
        for (String a : liste) {
            if (compteur.containsKey(a)) {
                compteur.put(a, compteur.get(a) + 1);
            } else {
                compteur.put(a, 1);
            }
        }

        // Article le plus fréquent
        String plusFrequent = null;
        int max = 0;
        for (Map.Entry<String, Integer> e : compteur.entrySet()) {
            if (e.getValue() > max) {
                max = e.getValue();
                plusFrequent = e.getKey();
            }
        }
        System.out.println("Article le plus fréquent : " + plusFrequent + " (" + max + "x)");

        // Afficher toutes les paires
        for (Map.Entry<String, Integer> e : compteur.entrySet()) {
            System.out.println(e.getKey() + " → " + e.getValue());
        }
    }
}