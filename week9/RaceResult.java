import java.util.Map;

/**
 * Interface for recording and retrieving race results.
 */
public interface RaceResult {
    void recordResult(Driver driver, int points);
    Map<Driver, Integer> getResults();
}