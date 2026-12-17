import java.util.Arrays;

public class Slice {

    public static double[] extractWindow(double[] samples, int start, int end) {
        if (start < 0 || start > end) {
            throw new IllegalArgumentException("Invalid start or end index");
        }

        return Arrays.copyOfRange(samples, start, end);
    }

    public static void main(String[] args) {
        double[] samples = {1.2, 3.4, 5.6};

        double[] result = extractWindow(samples, 1, 5);

        System.out.println(Arrays.toString(result));
    }
