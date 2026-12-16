import java.util.Scanner;

public class Q8BinaryVirus {
    static long[] removeLeastSignificantBits(long[] values, int spikes) {
        long[] result = new long[values.length];

        for (int i = 0; i < values.length; i++) {
            // Right shift by spikes removes that many least-significant bits.
            result[i] = values[i] >>> spikes;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] values = new long[n];

        for (int i = 0; i < n; i++) {
            values[i] = sc.nextLong();
        }

        int spikes = sc.nextInt();
        long[] result = removeLeastSignificantBits(values, spikes);

        for (int i = 0; i < result.length; i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(result[i]);
        }
        System.out.println();
        sc.close();
    }
}
