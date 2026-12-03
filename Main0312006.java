import java.util.*;

public class Main0312006 {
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

        System.out.print("The 3rd smallest element of the Array is: ");
        int val;
        
        for(int i=0 ;i<n-1; i++){
            for(int j=i+1; j<n; j++){
                if (arr[i]< arr[j]){ 
                    val = arr[i];
                    arr[i] = arr[j];
                    arr[j] = val;
                }
            }

        }

        System.out.println( arr[n-3]);
        

    }
}