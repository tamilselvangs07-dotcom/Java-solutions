import java.util.Arrays;

public class PacketDifference {

    public static int firstDiffIndex(byte[] primary, byte[] replica) {
        return Arrays.mismatch(primary, replica);
    }

    public static void main(String[] args) {
        byte[] first = {10, 20, 30, 40};
        byte[] same = {10, 20, 30, 40};
        byte[] different = {10, 20, 99, 40};
        byte[] shorter = {10, 20};

        System.out.println(firstDiffIndex(first, same));
        System.out.println(firstDiffIndex(first, different));
        System.out.println(firstDiffIndex(first, shorter));
    }
}