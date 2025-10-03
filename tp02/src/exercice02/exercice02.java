package exercice02;

import java.util.Scanner;

public class exercice02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la taille du tableau : ");
        int n = sc.nextInt();
        int[] t = new int[n];

        System.out.println("Entrez les éléments du tableau : ");
        for (int i = 0; i < n; i++) {
            t[i] = sc.nextInt();
        }
        System.out.print("Pivots : ");
        findPivots(t, n);

        sc.close();
    }

    public static void findPivots(int[] t, int n) {
        int[] maxLeft = new int[n];   
        int[] minRight = new int[n]; 
        
        maxLeft[0] = t[0];
        for (int i = 1; i < n; i++) {
            maxLeft[i] = Math.max(maxLeft[i - 1], t[i]);
        }

       
        minRight[n - 1] = t[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            minRight[i] = Math.min(minRight[i + 1], t[i]);
        }

        
        for (int i = 0; i < n; i++) {
            if ((i == 0 || maxLeft[i - 1] <= t[i]) &&
                (i == n - 1 || minRight[i + 1] >= t[i])) {
                System.out.print(t[i] + " ");
                found = true;
            }
        }

        if (!found) {
            System.out.print("Aucun pivot trouvé.");
        }
    }
}

