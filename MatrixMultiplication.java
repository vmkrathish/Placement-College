import java.util.*;




public class MatrixMultiplication {
    public static void main(String[] args) {
        int a[][] = {
            {1, 2, 3},
            {4, 5, 6}
        };

        int b[][] = {
            {7, 8},
            {9, 10},
            {11, 12}
        };
        int i, j, k, temp;
        int m = a.length;
        int n = a[0].length;
        int p = b[0].length;


        int c[][] = new int[m][p];

        for(i=0; i<m; i++){
            for(k=0; k<n; k++){
                temp = a[i][k];
                for(j=0; j<p; j++){
                    c[i][j] += temp * b[k][j];
                }
            }
        }
        for(i=0; i<m; i++){
            for(j=0; j<p; j++){
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
        
    }
}
    
