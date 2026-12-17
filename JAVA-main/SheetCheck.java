import java.util.Arrays;

public class SheetCheck {

    public static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    public static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {
        Object[][] first = {
            {"Name", "Score"},
            {"Mira", 95, new Object[] {"passed", 2.5}}
        };

        Object[][] second = {
            {"Name", "Score"},
            {"Mira", 95, new Object[] {"passed", 2.5}}
        };

        System.out.println(areSheetsEqual(first, second));
        System.out.println(sheetDigest(first) == sheetDigest(second));
    }
}