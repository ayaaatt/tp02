package exercice07;

import java.util.Scanner;

public class exercice07 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la taille du tableau : ");
        int n = sc.nextInt();
        int[] t = new int[n];

        System.out.println("Entrez les éléments du tableau : ");
        for (int i = 0; i < n; i++) {
            t[i] = sc.nextInt();
        }

        int majoritaire = findMajority(t, n);
        if (majoritaire == -1) {
            System.out.println("Aucun élément majoritaire trouvé.");
        } else {
            System.out.println("Élément majoritaire : " + majoritaire);
        }

        sc.close();
    }

    public static int findMajority(int[] t, int n) {
        // Étape 1 : trouver un candidat
        int candidate = t[0], count = 1;
        for (int i = 1; i < n; i++) {
            if (t[i] == candidate) {
                count++;
            } else {
                count--;
                if (count == 0) {
                    candidate = t[i];
                    count = 1;
                }
            }
        }

        // Étape 2 : vérifier si le candidat est réellement majoritaire
        count = 0;
        for (int i = 0; i < n; i++) {
            if (t[i] == candidate) count++;
        }

        if (count > n / 2) {
            return candidate;
        } else {
            return -1;
        }
    }
}
