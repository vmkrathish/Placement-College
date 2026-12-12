import java.util.*;

public class MainJavaCheck {
    public static void main(String[] args) {
        int[] a = {5, 2, 8, 1};

        Arrays.sort(a);
        System.out.println(Arrays.toString(a));
        Arrays.fill(a, 1, 3, 9);

        System.out.println(Arrays.toString(a));
    }
 }