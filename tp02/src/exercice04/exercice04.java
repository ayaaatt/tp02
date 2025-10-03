package exercice04;

import java.util.Scanner;
import java.util.Stack;

public class exercice04 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Entrez le nombre de lignes : ");
        int n = sc.nextInt();
        System.out.print("Entrez le nombre de colonnes : ");
        int m = sc.nextInt();

        int[][] mat = new int[n][m];
        System.out.println("Entrez la matrice binaire (0 ou 1) : ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        findMaxRectangle(mat, n, m);

        sc.close();
    }

    
    public static void findMaxRectangle(int[][] mat, int n, int m) {
        int[] hauteur = new int[m];
        int maxAire = 0;
        int[] bestCoords = new int[4]; 

        for (int i = 0; i < n; i++) {
           
            for (int j = 0; j < m; j++) {
                if (mat[i][j] == 1) {
                    hauteur[j] += 1;
                } else {
                    hauteur[j] = 0;
                }
            }

            
            int[] coords = maxRectangleHistogram(hauteur, i);
            int aire = (coords[2] - coords[0] + 1) * (coords[3] - coords[1] + 1);

            if (aire > maxAire) {
                maxAire = aire;
                bestCoords = coords;
            }
        }

        if (maxAire == 0) {
            System.out.println("Aucun rectangle de 1 trouvé.");
        } else {
            System.out.println("Plus grand rectangle de 1 trouvé :");
            System.out.println("Coin haut-gauche : (" + bestCoords[0] + ", " + bestCoords[1] + ")");
            System.out.println("Coin bas-droit  : (" + bestCoords[2] + ", " + bestCoords[3] + ")");
            System.out.println("Aire = " + maxAire);
        }
    }

   
    public static int[] maxRectangleHistogram(int[] heights, int currentRow) {
        Stack<Integer> stack = new Stack<>();
        int maxAire = 0;
        int startRow = 0, startCol = 0, endRow = 0, endCol = 0;
        int n = heights.length;

        for (int i = 0; i <= n; i++) {
            int h = (i == n) ? 0 : heights[i];
            while (!stack.isEmpty() && h < heights[stack.peek()]) {
                int height = heights[stack.pop()];
                int right = i - 1;
                int left = stack.isEmpty() ? 0 : stack.peek() + 1;

                int aire = height * (right - left + 1);
                if (aire > maxAire) {
                    maxAire = aire;
                    startRow = currentRow - height + 1;
                    endRow = currentRow;
                    startCol = left;
                    endCol = right;
                }
            }
            stack.push(i);
        }

        return new int[]{startRow, startCol, endRow, endCol};
    }
}
