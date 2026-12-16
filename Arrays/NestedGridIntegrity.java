import java.util.Arrays;

public class NestedGridIntegrity {
    static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {
        Object[][] a = {
            {"Ajay", 100, new Object[]{10, 20}},
            {"Java", 95.5}
        };

        Object[][] b = {
            {"Ajay", 100, new Object[]{10, 20}},
            {"Java", 95.5}
        };

        System.out.println(areSheetsEqual(a, b));
        System.out.println(sheetDigest(a));
        System.out.println(sheetDigest(b));
        System.out.println(sheetDigest(a) == sheetDigest(b));
    }
}
