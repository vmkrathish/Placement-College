import java.util.*;

class Parmeterized{
    

    Parmeterized(int x, int n){
        
        /*1 + 1/x + 1/x2 + 1/x3 + ….. +1/xn*/

        System.out.print("The series is:" + " 1 + ");
        for(int i=0; i<n; i++){
            System.out.print("1/" + x + "^" + (i+1) + " + ");
        }
        
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the x:");
        int x = sc.nextInt();

        System.out.println("Enter the series length:");
        int n = sc.nextInt();

        Parmeterized obj = new Parmeterized(x, n);
        
    }
}