import java.util.*;


class RankIncrementCounter{



    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter no of Visitings: ");
        int N = sc.nextInt();

        int arr[] = new int[N];

        for (int i=0; i<N; i++){
            arr[i] = sc.nextInt();
        }

        int c = 0, temp= arr[0];
        for(int i=1; i<N; i++){
            if (temp > arr[i]){
                c++;
            }
        }
        System.out.println("Number of ranks increased: " + c);

    }
}