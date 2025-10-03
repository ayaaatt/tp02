package exercice10;

import java.util.Scanner;

public class exercice10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = 3; // matrice 3x3
        int[][] mat = new int[n][n];

        System.out.println("Entrez les éléments de la matrice 3x3 :");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        if (isMagic(mat)) {
            System.out.println("La matrice est magique !");
        } else {
            System.out.println("La matrice n'est pas magique.");
        }

        sc.close();
    }

    public static boolean isMagic(int[][] mat) {
        int n = mat.length;
        int sommeRef = 0;

        // Somme de la première ligne comme référence
        for (int j = 0; j < n; j++) {
            sommeRef += mat[0][j];
        }

        // Vérifier toutes les lignes
        for (int i = 1; i < n; i++) {
            int sommeLigne = 0;
            for (int j = 0; j < n; j++) {
                sommeLigne += mat[i][j];
            }
            if (sommeLigne != sommeRef) return false;
        }

        // Vérifier toutes les colonnes
        for (int j = 0; j < n; j++) {
            int sommeCol = 0;
            for (int i = 0; i < n; i++) {
                sommeCol += mat[i][j];
            }
            if (sommeCol != sommeRef) return false;
        }

        // Vérifier diagonale principale
        int diag1 = 0;
        for (int i = 0; i < n; i++) diag1 += mat[i][i];
        if (diag1 != sommeRef) return false;

        // Vérifier diagonale secondaire
        int diag2 = 0;
        for (int i = 0; i < n; i++) diag2 += mat[i][n - 1 - i];
        if (diag2 != sommeRef) return false;

        return true;
    }
}
