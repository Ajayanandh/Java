import java.util.Scanner;

public class Q5PythagoreanTriplets {
    static void generateTriplets(int limit) {
        // Euclid's formula generates primitive Pythagorean triplets.
        // The sample includes c = limit, so this uses c <= limit.
        for (int m = 2; m * m + 1 <= limit; m++) {
            for (int n = 1; n < m; n++) {
                // Opposite parity and coprime values avoid duplicates
                // and generate primitive triplets.
                if (((m - n) % 2 == 1) && gcd(m, n) == 1) {
                    int a = m * m - n * n;
                    int b = 2 * m * n;
                    int c = m * m + n * n;

                    if (c <= limit) {
                        System.out.println(a + " " + b + " " + c);
                    }
                }
            }
        }
    }

    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter limit: ");
        int limit = sc.nextInt();
        generateTriplets(limit);
        sc.close();
    }
}
