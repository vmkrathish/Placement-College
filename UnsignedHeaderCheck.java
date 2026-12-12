import java.util.Arrays;

public class UnsignedHeaderCheck {

    // Compare two byte arrays
    static int compareUnsignedHeaders(byte[] left, byte[] right) {
        return Arrays.compareUnsigned(left, right);
    }

    public static void main(String[] args) {

        byte[] left = {(byte) 200};
        byte[] right1 = {(byte) 50};
        byte[] right2 = {(byte) 127};

        // Compare unsigned values
        assert compareUnsignedHeaders(left, right1) > 0;
        assert compareUnsignedHeaders(left, right2) > 0;

        System.out.println("200 > 50 : " +
                (compareUnsignedHeaders(left, right1) > 0));

        System.out.println("200 > 127 : " +
                (compareUnsignedHeaders(left, right2) > 0));

        System.out.println("All assertions passed!");
    }
}