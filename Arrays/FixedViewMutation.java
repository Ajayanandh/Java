import java.util.Arrays;
import java.util.List;

public class FixedViewMutation {
    static List<String> resetShiftRoster(String[] roster, String defaultRole) {
        Arrays.fill(roster, defaultRole);
        return Arrays.asList(roster);
    }

    public static void main(String[] args) {
        String[] roster = {"Manager", "Developer", "Tester"};
        List<String> list = resetShiftRoster(roster, "OPEN");

        System.out.println(list);

        list.set(1, "Developer");
        System.out.println(Arrays.toString(roster));

        try {
            list.add("Designer");
            throw new AssertionError("add() should not be supported");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot add elements");
        }
    }
}
