import java.util.Arrays;

public class FirstDivergentPacket {
    static int firstDiffIndex(byte[] primary, byte[] replica) {
        // Returns the first differing index, or -1 if equal.
        // If one array is a prefix of the other, returns the shorter length.
        return Arrays.mismatch(primary, replica);
    }

    public static void main(String[] args) {
        byte[] primary = {10, 20, 30, 40};
        byte[] replica = {10, 20, 35, 40};
        System.out.println(firstDiffIndex(primary, replica));
    }
}
