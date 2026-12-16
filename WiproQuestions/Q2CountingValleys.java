import java.util.Scanner;

public class Q2CountingValleys {
    static int countingValleys(int n, String path) {
        int level = 0;
        int valleys = 0;

        for (int i = 0; i < n; i++) {
            char step = path.charAt(i);

            // A valley begins when we step down from sea level.
            if (step == 'D') {
                level--;
            } else if (step == 'U') {
                level++;
                // Reaching sea level by stepping up completes a valley.
                if (level == 0) {
                    valleys++;
                }
            }
        }
        return valleys;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String path = sc.next().trim();

        System.out.println(countingValleys(n, path));
        sc.close();
    }
}
