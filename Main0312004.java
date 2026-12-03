import java.util.*;

public class Main0312004 {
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

        System.out.print("Sum of the Array are: ");
        int sum = 0;
        for(int i=0; i<n; i++){
            sum += arr[i];
        }
        System.out.println(sum);    
    }
}