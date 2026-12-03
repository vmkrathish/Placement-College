
import java.util.*;

public class Merchant{

    static int sockMerchant(int n, int[] arr) {

        int count = 0;

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i =0; i<n; i++){
            if( map.containsKey(arr[i])){
                count++;
                map.remove(arr[i]);
            }
            else{
                map.put(arr[i], 1);
            }
        }

        return count;
    }

   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of colours: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i =0; i<n; i++){
            System.out.print("Colour " + (i+1) + ": ");
            int temp = sc.nextInt();
            if (temp < 1 || temp > 100){
                System.out.println("Invalid Colour");
                i--;
                continue;
            }
            arr[i] = temp;
        }

        int result = sockMerchant(n, arr);
        System.out.println("Number of pairs of socks: " + result);
    }
}