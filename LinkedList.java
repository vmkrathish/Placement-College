import java.util.*;


public class LinkedList {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] arr = new int[n][2];
        for (int i=0; i<n; i++){
            String s = sc.nextLine();
            String[] str = s.trim().split("");
            arr[i][0] = Integer.parseInt(str[0]);
            arr[i][1] = Integer.parseInt(str[1]);
        }
        int c = 0;
        for (int i=0; i<n; i++){
            c += arr[i][0] + arr[i][1];
        }
        System.out.println(c);
    }
}