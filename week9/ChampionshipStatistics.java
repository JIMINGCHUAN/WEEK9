import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Utility class for championship statistics.
 */
public class ChampionshipStatistics {

    private ChampionshipStatistics() {
        // Prevent instantiation
    }

    public static double calculateAveragePointsPerDriver(List<Driver> drivers) {
        if (drivers.isEmpty()) {
            return 0;
        }

        int total = ChampionshipManager.getTotalChampionshipPoints(drivers);
        return (double) total / drivers.size();
    }

    public static String getMostSuccessfulCountry(List<Driver> drivers) {
        if (drivers.isEmpty()) {
            return "No country";
        }

        Map<String, Integer> countryPoints = new HashMap<>();

        for (Driver driver : drivers) {
            String country = driver.getCountry();
            int points = driver.getTotalPoints();
            countryPoints.put(country, countryPoints.getOrDefault(country, 0) + points);
        }

        String bestCountry = "";
        int maxPoints = -1;

        for (Map.Entry<String, Integer> entry : countryPoints.entrySet()) {
            if (entry.getValue() > maxPoints) {
                maxPoints = entry.getValue();
                bestCountry = entry.getKey();
            }
        }

        return bestCountry;
    }

    public static int countTotalRacesHeld() {
        return RallyRaceResult.getTotalRaces();
    }
}