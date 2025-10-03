package exercice05;

import java.util.Scanner;

public class exercice05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la taille du tableau : ");
        int n = sc.nextInt();
        int[] t = new int[n];

        System.out.println("Entrez les éléments du tableau : ");
        for (int i = 0; i < n; i++) {
            t[i] = sc.nextInt();
        }

        if (isCircularPermutation(t, n)) {
            System.out.println("Le tableau est une permutation circulaire valide.");
        } else {
            System.out.println("Le tableau n'est pas une permutation circulaire valide.");
        }

        sc.close();
    }

    public static boolean isCircularPermutation(int[] t, int n) {
        boolean[] present = new boolean[n + 1]; /
        for (int i = 0; i < n; i++) {
            if (t[i] < 1 || t[i] > n || present[t[i]]) {
                return false;
            }
            present[t[i]] = true;
        }

       
        int index1 = -1;
        for (int i = 0; i < n; i++) {
            if (t[i] == 1) {
                index1 = i;
                break;
            }
        }

       
        for (int i = 0; i < n; i++) {
            int expected = (i + 1); // 1..n
            int actual = t[(index1 + i) % n]; // rotation circulaire
            if (actual != expected) {
                return false;
            }
        }

        return true;
    }
}
