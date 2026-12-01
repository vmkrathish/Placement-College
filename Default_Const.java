import java.util.*;

class Default_Const{

    int x, n;
    Default_Const(){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the x:");
        x = sc.nextInt();

        System.out.println("Enter the series length:");
        n = sc.nextInt();

    }


    public static void main(String[] args){
        

        Default_Const obj = new Default_Const();
        int temp = obj.x;
        for(int i=0; i<obj.n; i++){
            System.out.print(temp  * (i+1) + " , ");
            temp = temp * (i+1);

        }

    }

}