import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Q1SockMerchant {
    static int sockMerchant(int n, int[] ar) {
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int color : ar) {
            frequency.put(color, frequency.getOrDefault(color, 0) + 1);
        }

        int pairs = 0;
        for (int count : frequency.values()) {
            pairs += count / 2;
        }
        return pairs;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] ar = new int[n];

        for (int i = 0; i < n; i++) {
            ar[i] = sc.nextInt();
        }

        System.out.println(sockMerchant(n, ar));
        sc.close();
    }
}
