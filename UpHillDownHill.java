import java.util.*;

class UpHillDownHill{

    static int countValley(int n, char[] arr){
        
        int c=0, seaLevel=0;
        boolean isValley = false;

        for(int i=0; i<n; i++){
            if(arr[i] == 'U'){
                seaLevel++;
                if (seaLevel == 0){
                    c++;
                 }
            }
            else if(arr[i] == 'D'){
                seaLevel--;
            }
        }

        return c;
    }
    


    public static void main(String[] args){

        System.out.print("Enter the number of steps: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        char[] steps = new char[n];
        System.out.print("Enter the Steps: ");
        for(int i=0; i<n; i++){
            steps[i] = sc.next().charAt(0);
        }

        int result = countValley(n, steps);

        System.out.println("Number of valleys Gary walked: " + result);

    }
}