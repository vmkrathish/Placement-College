import java.util.Arrays;

public class Main111226003 {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};

        Arrays.fill(a, 3, 5, 0);
        System.out.println(Arrays.toString(a));
    }
}