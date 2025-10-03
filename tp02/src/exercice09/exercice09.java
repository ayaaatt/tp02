package exercice09;

import java.util.Scanner;

public class exercice09 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la taille de la matrice carrée : ");
        int n = sc.nextInt();
        int[][] mat = new int[n][n];

        System.out.println("Entrez les éléments de la matrice :");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        int diff = diagonalDifference(mat, n);
        System.out.println("Valeur absolue de la différence des diagonales : " + diff);

        sc.close();
    }

    public static int diagonalDifference(int[][] mat, int n) {
        int diagPrincipal = 0;
        int diagSecondaire = 0;

        for (int i = 0; i < n; i++) {
            diagPrincipal += mat[i][i];
            diagSecondaire += mat[i][n - 1 - i];
        }

        return Math.abs(diagPrincipal - diagSecondaire);
    }
}
