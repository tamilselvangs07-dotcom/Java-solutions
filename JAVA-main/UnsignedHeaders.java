import java.util.Arrays;

public class UnsignedHeaders {

    public static int compareUnsignedHeaders(byte[] left, byte[] right) {
        return Arrays.compareUnsigned(left, right);
    }

    public static void main(String[] args) {
        byte[] value200 = {(byte) 200};
        byte[] value50 = {(byte) 50};
        byte[] value127 = {(byte) 127};

        if (compareUnsignedHeaders(value200, value50) <= 0) {
            throw new AssertionError("200 should be after 50");
        }

        if (compareUnsignedHeaders(value200, value127) <= 0) {
            throw new AssertionError("200 should be after 127");
        }

        System.out.println("Both assertions passed");
    }
}