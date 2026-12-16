import java.util.Scanner;

public class Q7ClassMonitor {
    static int countNamesCut(int n, int[] ranks) {
        if (n == 0) return 0;

        int minimumRank = ranks[0];
        int cutCount = 0;

        // A name is cut whenever a strictly better (smaller) rank arrives.
        for (int i = 1; i < n; i++) {
            if (ranks[i] < minimumRank) {
                cutCount++;
                minimumRank = ranks[i];
            }
        }
        return cutCount;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] ranks = new int[n];

        for (int i = 0; i < n; i++) {
            ranks[i] = sc.nextInt();
        }

        System.out.println(countNamesCut(n, ranks));
        sc.close();
    }
}
