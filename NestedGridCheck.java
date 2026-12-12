import java.util.Arrays;

public class NestedGridCheck {

    // Compare two spreadsheet snapshots
    static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    // Generate hash code for spreadsheet
    static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] sheet1 = {
            {"Name", 101, 85.5},
            {"Age", 21, new Object[]{"CS", "Java"}}
        };

        Object[][] sheet2 = {
            {"Name", 101, 85.5},
            {"Age", 21, new Object[]{"CS", "Java"}}
        };

        // Compare sheets
        System.out.println("Sheets Equal: " +
                areSheetsEqual(sheet1, sheet2));

        // Generate hash codes
        System.out.println("Sheet 1 Digest: " +
                sheetDigest(sheet1));

        System.out.println("Sheet 2 Digest: " +
                sheetDigest(sheet2));
    }
}