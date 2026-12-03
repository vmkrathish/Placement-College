
import java.util.*;

class Main0312003{
    public static void main(String[] args) {
        int[] list = new int[10];
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int n = sc.nextInt();

        for(int i=0; i<n; i++){
            System.out.println("Element " + i + ": ");
            list[i] = sc.nextInt();
        }
        
        System.out.println("Elements are: ");

        for(int i=0; i<list.length; i++){
            System.out.println("Element " + i + ": " + list[i]);
        }
    }
}