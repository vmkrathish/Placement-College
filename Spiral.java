import java.util.*;


class Spiral{
    public static void main(String[] args){
        System.out.print("Enter the no of rows: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.print("Enter the no of columns: ");
        int m = sc.nextInt();
        int[][] arr = new int[n][m];
        System.out.println("Enter the elements of the matrix:");

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                System.out.print("Element [" + i + "," + j + "]: ");
                arr[i][j] = sc.nextInt();
            }
        }
        int top = 0, bottom = n-1, left = 0, right = m-1;
        System.out.println("The elements of the matrix in spiral order are: ");
        while(top <= bottom && left <= right){
                
            for(int i=left; i<=right; i++){
                System.out.print(arr[top][i] + " ");
            }
            top++;
            for(int i=top; i<=bottom; i++){
                System.out.print(arr[i][right] + " ");
            }
            right--;
            if(top <= bottom){
                for(int i=right; i>=left; i--){
                    System.out.print(arr[bottom][i] + " ");
                }
                bottom--;
            }
            if(left <= right){
                for(int i=bottom; i>=top; i--){
                    System.out.print(arr[i][left] + " ");
                }
                left++;
            }
        }
        
    }
}