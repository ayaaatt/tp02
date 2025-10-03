package exercice06;

import java.util.Scanner;

public class exercice06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la taille du tableau : ");
        int n = sc.nextInt();
        int[] t = new int[n];

        System.out.println("Entrez les éléments du tableau : ");
        for (int i = 0; i < n; i++) {
            t[i] = sc.nextInt();
        }

        int maxSum = kadane(t);
        System.out.println("Somme maximale d'une sous-suite contiguë = " + maxSum);

        sc.close();
    }

   
    public static int kadane(int[] t) {
        int maxSoFar = t[0];   
        int maxEndingHere = t[0];
        for (int i = 1; i < t.length; i++) {
            maxEndingHere = Math.max(t[i], maxEndingHere + t[i]);
            maxSoFar = Math.max(maxSoFar, maxEndingHere);
        }

        return maxSoFar;
    }
}
