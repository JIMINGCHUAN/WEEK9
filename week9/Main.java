import java.util.List;
import java.util.Map;

/**
 * Main class to demonstrate the Rally Championship Management System.
 */
public class Main {
    public static void main(String[] args) {
        ChampionshipManager manager = ChampionshipManager.getInstance();

        RallyCar gravelToyota = new GravelCar("Toyota", "GR Yaris Rally1", 420);
        RallyCar asphaltHyundai = new AsphaltCar("Hyundai", "i20 N Rally1", 430);
        RallyCar gravelFord = new GravelCar("Ford", "Puma Rally1", 410);
        RallyCar asphaltToyota = new AsphaltCar("Toyota", "GR Yaris Asphalt Spec", 425);

        Driver driver1 = new Driver("Sebastien Ogier", "France", gravelToyota);
        Driver driver2 = new Driver("Kalle Rovanpera", "Finland", asphaltHyundai);
        Driver driver3 = new Driver("Ott Tanak", "Estonia", gravelFord);
        Driver driver4 = new Driver("Thierry Neuville", "Belgium", asphaltToyota);

        manager.registerDriver(driver1);
        manager.registerDriver(driver2);
        manager.registerDriver(driver3);
        manager.registerDriver(driver4);

        RallyRaceResult race1 = new RallyRaceResult("Rally Finland", "Jyvaskyla", "Gravel");
        race1.recordResult(driver1, 25);
        race1.recordResult(driver3, 18);
        race1.recordResult(driver2, 15);
        race1.recordResult(driver4, 12);
        manager.addRaceResult(race1);

        // Demonstrate car switching before race 2
        driver1.setCar(new AsphaltCar("Toyota", "GR Yaris Asphalt", 428));
        driver2.setCar(new GravelCar("Toyota", "GR Yaris Gravel", 422));

        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally", "Monaco", "Asphalt");
        race2.recordResult(driver2, 25);
        race2.recordResult(driver4, 18);
        race2.recordResult(driver1, 15);
        race2.recordResult(driver3, 12);
        manager.addRaceResult(race2);

        System.out.println("===== CHAMPIONSHIP STANDINGS =====");
        List<Driver> standings = ChampionshipManager.getChampionshipStandings(manager.getDrivers());
        for (int i = 0; i < standings.size(); i++) {
            System.out.println((i + 1) + ". " + standings.get(i));
        }

        System.out.println();
        System.out.println("===== CHAMPIONSHIP LEADER =====");
        Driver leader = ChampionshipManager.getLeadingDriver(manager.getDrivers());
        if (leader != null) {
            System.out.println(leader.getName() + " with " + leader.getTotalPoints() + " points");
        }

        System.out.println();
        System.out.println("===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + Driver.getTotalDrivers());
        System.out.println("Total Races: " + ChampionshipStatistics.countTotalRacesHeld());
        System.out.printf("Average Points Per Driver: %.2f%n",
                ChampionshipStatistics.calculateAveragePointsPerDriver(manager.getDrivers()));
        System.out.println("Most Successful Country: " +
                ChampionshipStatistics.getMostSuccessfulCountry(manager.getDrivers()));
        System.out.println("Total Championship Points: " +
                ChampionshipManager.getTotalChampionshipPoints(manager.getDrivers()));

        System.out.println();
        System.out.println("===== RACE RESULTS =====");
        for (RallyRaceResult race : manager.getRaceResults()) {
            System.out.println(race);
            int position = 1;
            for (Map.Entry<Driver, Integer> entry : race.getResults().entrySet()) {
                System.out.println(" Position " + position + ": " +
                        entry.getKey().getName() + " - " + entry.getValue() + " points");
                position++;
            }
        }

        System.out.println();
        System.out.println("===== CAR PERFORMANCE RATINGS =====");
        System.out.println("Driver 1 current car: " + driver1.getCar());
        System.out.println("Performance: " + driver1.getCar().calculatePerformance());

        System.out.println("Driver 2 current car: " + driver2.getCar());
        System.out.println("Performance: " + driver2.getCar().calculatePerformance());

        System.out.println("Sample Gravel Car Performance: " + gravelToyota.calculatePerformance());
        System.out.println("Sample Asphalt Car Performance: " + asphaltHyundai.calculatePerformance());
    }
}