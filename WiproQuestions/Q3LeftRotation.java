import java.util.Scanner;

public class Q3LeftRotation {
    static int[] rotLeft(int[] a, int d) {
        int n = a.length;
        d %= n; // Rotating n times returns the original array.
        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            result[i] = a[(i + d) % n];
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int d = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int[] result = rotLeft(a, d);
        for (int i = 0; i < result.length; i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(result[i]);
        }
        System.out.println();
        sc.close();
    }
}
