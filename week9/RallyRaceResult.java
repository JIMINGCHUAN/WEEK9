import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Stores the results of a single rally race.
 */
public class RallyRaceResult implements RaceResult {
    private String raceName;
    private String location;
    private String surfaceType;
    private Map<Driver, Integer> results;

    private static int totalRaces = 0;

    public RallyRaceResult(String raceName, String location, String surfaceType) {
        this.raceName = raceName;
        this.location = location;
        this.surfaceType = surfaceType;
        this.results = new LinkedHashMap<>();
        totalRaces++;
    }

    @Override
    public void recordResult(Driver driver, int points) {
        results.put(driver, points);
        driver.addPoints(points);
    }

    @Override
    public Map<Driver, Integer> getResults() {
        return results;
    }

    public String getRaceName() {
        return raceName;
    }

    public String getLocation() {
        return location;
    }

    public String getSurfaceType() {
        return surfaceType;
    }

    public static int getTotalRaces() {
        return totalRaces;
    }

    @Override
    public String toString() {
        return "Race: " + raceName + " (" + location + ", " + surfaceType + ")";
    }
}