import java.util.Arrays;

public class BulkPriceAdjustment {
    static double[] computeDailyBalances(double initialCapital, double[] factors) {
        double[] balances = factors.clone();

        Arrays.parallelPrefix(balances, (a, b) -> a * b);

        for (int i = 0; i < balances.length; i++) {
            balances[i] *= initialCapital;
        }

        boolean allFinite = Arrays.stream(balances).allMatch(Double::isFinite);
        if (!allFinite) {
            throw new ArithmeticException("A balance is not finite");
        }

        return balances;
    }

    public static void main(String[] args) {
        double[] factors = {1.01, 0.99, 1.02};
        double[] result = computeDailyBalances(1000, factors);
        System.out.println(Arrays.toString(result));
    }
}
