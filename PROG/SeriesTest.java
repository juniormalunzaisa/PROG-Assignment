
import com.mycompany.main.Series;
import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author RC_Student_lab
 */
public class SeriesTest {
    
    static ArrayList<Series> seriesList = new ArrayList<>();

    public static void main(String[] args) {
        // Seed some sample series
        seriesList.add(new Series("S001", "Breaking Bad", 18, 62));
        seriesList.add(new Series("S002", "Stranger Things", 13, 34));
        seriesList.add(new Series("S003", "Arcane", 16, 9));

        System.out.println("====== Running Series Tests ======\n");

        TestSearchSeries();
        TestSearchSeries_SeriesNotFound();
        TestUpdateSeries();
        TestDeleteSeries();
        TestDeleteSeries_SeriesNotFound();
        TestSeriesAgeRestriction_AgeValid();
        TestSeriesAgeRestriction_SeriesAgeInvalid();
    }

    public static void TestSearchSeries() {
        System.out.println("? TestSearchSeries()");
        Series found = searchSeriesById("S001");
        if (found != null) {
            System.out.println(" Found series:\n" + found);
        } else {
            System.out.println(" Series not found.");
        }
        System.out.println();
    }

    public static void TestSearchSeries_SeriesNotFound() {
        System.out.println("? TestSearchSeries_SeriesNotFound()");
        Series found = searchSeriesById("S999");
        if (found == null) {
            System.out.println(" Correctly did not find non-existent series.");
        } else {
            System.out.println(" Error: Found a series that shouldn't exist.");
        }
        System.out.println();
    }

    public static void TestUpdateSeries() {
        System.out.println("?️ TestUpdateSeries()");
        Series original = searchSeriesById("S002");
        if (original != null) {
            Series updated = new Series(original, "Stranger Things: Season 5");
            seriesList.remove(original);
            seriesList.add(updated);
            System.out.println(" Series updated:\n" + updated);
        } else {
            System.out.println(" Could not find series to update.");
        }
        System.out.println();
    }

    public static void TestDeleteSeries() {
        System.out.println("?️ TestDeleteSeries()");
        Series toDelete = searchSeriesById("S003");
        if (toDelete != null) {
            seriesList.remove(toDelete);
            System.out.println(" Deleted series:\n" + toDelete);
        } else {
            System.out.println(" Could not find series to delete.");
        }
        System.out.println();
    }

    public static void TestDeleteSeries_SeriesNotFound() {
        System.out.println("?️ TestDeleteSeries_SeriesNotFound()");
        Series toDelete = searchSeriesById("S404");
        if (toDelete == null) {
            System.out.println(" Correctly did not find series to delete.");
        } else {
            System.out.println(" Error: Series should not exist.");
        }
        System.out.println();
    }

    public static void TestSeriesAgeRestriction_AgeValid() {
        System.out.println("🧪 TestSeriesAgeRestriction_AgeValid()");
        int validAge = 16;
        try {
            Series s = new Series("S010", "Young Justice", validAge, 26);
            System.out.println(" Series created with valid age:\n" + s);
        } catch (Exception e) {
            System.out.println(" Failed to create series with valid age.");
        }
        System.out.println();
    }

    public static void TestSeriesAgeRestriction_SeriesAgeInvalid() {
        System.out.println(" TestSeriesAgeRestriction_SeriesAgeInvalid()");
        int invalidAge = -5;
        try {
            Series s = new Series("S011", "Ghost Hunters", invalidAge, 10);
            System.out.println(" Error: Series created with invalid age:\n" + s);
        } catch (IllegalArgumentException e) {
            System.out.println(" Correctly caught invalid age: " + e.getMessage());
        } catch (Exception e) {
            System.out.println(" Unexpected error: " + e.getMessage());
        }
        System.out.println();
    }

    // Search helper method
    public static Series searchSeriesById(String id) {
        for (Series s : seriesList) {
            if (s.getId().equals(id)) {
                return s;
            }
        }
        return null;
    }
}


