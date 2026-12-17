import java.util.Arrays;
import java.util.List;

public class ShiftRoster {

    public static List<String> resetShiftRoster(
            String[] roster, String defaultRole) {

        Arrays.fill(roster, defaultRole);

        return Arrays.asList(roster);
    }

    public static void main(String[] args) {
        String[] roster = {"Manager", "Cashier", "Cleaner"};

        List<String> rosterView =
            resetShiftRoster(roster, "OPEN");

        rosterView.set(1, "Cashier");

        System.out.println(Arrays.toString(roster));

        try {
            rosterView.add("Security");
        } catch (UnsupportedOperationException exception) {
            System.out.println("Adding an item is not allowed");
        }
    }
}