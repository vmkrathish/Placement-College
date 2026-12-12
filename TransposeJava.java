import java.util.*;


public class TransposeJava{

    public static void main(String[] args) {
        
        
        int a[][] = {
            {1, 2},
            {3, 4}
        };


        int m = a.length, n = a[0].length;
        int b[][] = new int[n][m];


        int temp;
        for(int i=0; i<m; i++){
            for(int j = i+1; j<m ; j++){
                temp = a[i][j];
                a[i][j] = a[j][i];
                a[j][i] = temp;
            }
        }
        for(int i=0; i<a.length; i++){
            for(int j=0; j<a[0].length; j++){
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}