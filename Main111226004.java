import java.util.Arrays;

public class Main111226004 {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        int[] b = {1, 2, 4, 3, 5};

        System.out.println(Arrays.mismatch(a, b));
    }
}