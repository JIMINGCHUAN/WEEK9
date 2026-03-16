import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Singleton manager for the rally championship.
 */
public class ChampionshipManager {
    private static ChampionshipManager instance;

    private List<Driver> drivers;
    private List<RallyRaceResult> raceResults;

    private ChampionshipManager() {
        drivers = new ArrayList<>();
        raceResults = new ArrayList<>();
    }

    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    public void registerDriver(Driver driver) {
        drivers.add(driver);
    }

    public void addRaceResult(RallyRaceResult raceResult) {
        raceResults.add(raceResult);
    }

    public List<Driver> getDrivers() {
        return drivers;
    }

    public List<RallyRaceResult> getRaceResults() {
        return raceResults;
    }

    public static List<Driver> getChampionshipStandings(List<Driver> drivers) {
        List<Driver> standings = new ArrayList<>(drivers);
        standings.sort(Comparator.comparingInt(Driver::getTotalPoints).reversed());
        return standings;
    }

    public static Driver getLeadingDriver(List<Driver> drivers) {
        if (drivers.isEmpty()) {
            return null;
        }

        Driver leader = drivers.get(0);
        for (Driver driver : drivers) {
            if (driver.getTotalPoints() > leader.getTotalPoints()) {
                leader = driver;
            }
        }
        return leader;
    }

    public static int getTotalChampionshipPoints(List<Driver> drivers) {
        int total = 0;
        for (Driver driver : drivers) {
            total += driver.getTotalPoints();
        }
        return total;
    }
}