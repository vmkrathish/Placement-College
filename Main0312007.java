import java.util.*;

public class Main0312007 {
    public static void main(String[] args) {
        System.out.print("Enter the number of elements in the array: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];


        for(int i =0; i<n; i++){
            System.out.print("Element " + i + ": ");
            arr[i] = sc.nextInt();
        }

        System.out.println();


        System.out.print("Enter the key: ");
        int R = sc.nextInt();

        //left rotate
        for (int i=0; i<R; i++){
            int temp = arr[0];
            for(int j=0; j<n-1; j++){
                arr[j] = arr[j+1];
            }
            arr[n-1] = temp;
        }

        System.out.print("The Array after left rotation is: ");
        for(int i=0; i<n; i++){
            System.out.print(arr[i] + " ");
        }

        System.out.println("\n\n");
        //right rotate
        for (int i=0; i<R; i++){
            int temp = arr[n-1];
            for(int j=n-1; j>0; j--){
                arr[j] = arr[j-1];
            }
            arr[0] = temp;
        }

        System.out.print("The Array after right rotation is: ");
        for(int i=0; i<n; i++){
            System.out.print(arr[i] + " ");
        }
        
    }
}