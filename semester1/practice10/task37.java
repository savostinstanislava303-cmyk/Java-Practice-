package practice10;

interface PowerProducer {
    double produceMw();
}
interface WeatherDependent {
    void updateWeatherCondition(double factor);
}
abstract class AbstractPowerStation implements PowerProducer {
    private final String stationId;
    public AbstractPowerStation(String stationId) {
        this.stationId = stationId;
    }
    public String getStationId() {
        return stationId;
    }
    public final double getNetOutputMw() {
        return produceMw() * 0.95;
    }
}
class NuclearStation extends AbstractPowerStation {
    private final double baseOutput;
    public NuclearStation(String stationId, double baseOutput) {
        super(stationId);
        this.baseOutput = baseOutput;
    }
    @Override
    public double produceMw() {
        return baseOutput;
    }
}
class SolarFarmStation extends AbstractPowerStation
        implements WeatherDependent {
    private double baseOutput;
    private double weatherFactor = 1.0;
    public SolarFarmStation(String stationId, double baseOutput) {
        super(stationId);
        this.baseOutput = baseOutput;
    }
    @Override
    public void updateWeatherCondition(double factor) {
        weatherFactor = factor;
    }
    @Override
    public double produceMw() {
        return baseOutput * weatherFactor;
    }
}
class HydroDamStation extends AbstractPowerStation
        implements WeatherDependent {
    private double baseOutput;
    private double weatherFactor = 1.0;
    public HydroDamStation(String stationId, double baseOutput) {
        super(stationId);
        this.baseOutput = baseOutput;
    }
    @Override
    public void updateWeatherCondition(double factor) {
        weatherFactor = factor;
    }
    @Override
    public double produceMw() {
        return baseOutput * weatherFactor;
    }
}
public class task37 {
    public static void main(String[] args) {
        PowerProducer[] stations = {
                new NuclearStation("NUC-001", 1000),
                new SolarFarmStation("SOL-001", 300),
                new HydroDamStation("HYD-001", 500),
                new NuclearStation("NUC-002", 800)
        };
        double[] weatherFactors = {
                1.0,
                0.75,
                0.90,
                1.0
        };
        double totalGeneration = 0;
        System.out.println("=== SMART GRID CONTROLLER ===");
        for (int i = 0; i < stations.length; i++) {
            PowerProducer station = stations[i];
            if (station instanceof WeatherDependent wd) {
                wd.updateWeatherCondition(weatherFactors[i]);
                System.out.println("\nПогодний коефіцієнт оновлено.");
            }
            AbstractPowerStation powerStation =
                    (AbstractPowerStation) station;
            double grossOutput = station.produceMw();
            double netOutput = powerStation.getNetOutputMw();
            System.out.println("\nСтанція: "
                    + powerStation.getStationId());
            System.out.println("Генерація: "
                    + grossOutput + " MW");
            System.out.println("Після втрат мережі: "
                    + netOutput + " MW");
            totalGeneration += netOutput;
        }
        System.out.println("\n==============================");
        System.out.println("Сумарна генерація мережі: "
                + totalGeneration + " MW");
        System.out.println("==============================");
    }
}

