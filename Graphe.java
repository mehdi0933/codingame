package com.example.demo;
import java.util.*;

public class Graphe {

  public static void main(String[] args) {

    Map<String, List<String>> maCarte = new HashMap<>();

    maCarte.put("Alice", Arrays.asList("Bob", "Charlie"));
    maCarte.put("Bob", Arrays.asList("David"));
    maCarte.put("Charlie", Arrays.asList("David"));
    maCarte.put("David", new ArrayList<>()); // Pas d'amis

    System.out.println("Début de l'exploration à partir d'Alice :\n");

    explorerGraphe(maCarte, "Alice");

    System.out.println("\nExploration terminée !");
  }

  public static void explorerGraphe(Map<String, List<String>> graphe, String depart) {

    Queue<String> fileAttente = new LinkedList<>();
    Set<String> dejaVus = new HashSet<>();


    fileAttente.add(depart);
    dejaVus.add(depart);


    while (!fileAttente.isEmpty()) {

      String personne = fileAttente.poll();
      System.out.println("-> Je visite : " + personne);

      List<String> sesAmis = graphe.get(personne);

      if (sesAmis != null) {
        for (String ami : sesAmis) {

          if (!dejaVus.contains(ami)) {
            fileAttente.add(ami);
            dejaVus.add(ami);

            System.out.println("   (Découverte de " + ami + ", ajouté à la file)");
          }
        }
      }
    }
  }
}