package exercice08;

import java.util.Scanner;

public class exercice08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Lecture du tableau
        System.out.print("Entrez la taille du tableau : ");
        int n = sc.nextInt();
        int[] t = new int[n];

        System.out.println("Entrez les éléments du tableau (valeurs entre 1 et n) : ");
        for (int i = 0; i < n; i++) {
            t[i] = sc.nextInt();
        }

        findMissingNumbers(t, n);

        sc.close();
    }

    public static void findMissingNumbers(int[] t, int n) {
        boolean[] present = new boolean[n + 1]; // indicateur pour chaque nombre 1..n

        // Marquer les nombres présents
        for (int i = 0; i < t.length; i++) {
            if (t[i] >= 1 && t[i] <= n) {
                present[t[i]] = true;
            }
        }

        // Afficher les nombres manquants
        System.out.print("Nombres manquants : ");
        boolean found = false;
        for (int i = 1; i <= n; i++) {
            if (!present[i]) {
                System.out.print(i + " ");
                found = true;
            }
        }

        if (!found) {
            System.out.print("Aucun nombre manquant.");
        }
    }
}
