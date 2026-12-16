import java.util.Scanner;

public class Q9CountNumbersWithKSetBits {
    static int countNumbers(int n, int k) {
        int count = 0;

        // Count integers in [0, n) whose binary representation has k set bits.
        for (int value = 0; value < n; value++) {
            if (Integer.bitCount(value) == k) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();

        System.out.println(countNumbers(n, k));
        sc.close();
    }
}
