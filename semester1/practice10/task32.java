package practice10;

interface HazardousCargo {
    int getHazardClass();
}
interface RefrigeratedCargo {
    double getRequiredTempC();
}
class CargoContainer {
    private String name;
    public CargoContainer(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
}
class Electronics extends CargoContainer {
    public Electronics(String name) {
        super(name);
    }
}
class Chemicals extends CargoContainer implements HazardousCargo {
    private int hazardClass;
    public Chemicals(String name, int hazardClass) {
        super(name);
        this.hazardClass = hazardClass;
    }
    @Override
    public int getHazardClass() {
        return hazardClass;
    }
}
class FrozenFood extends CargoContainer implements RefrigeratedCargo {
    private double requiredTempC;
    public FrozenFood(String name, double requiredTempC) {
        super(name);
        this.requiredTempC = requiredTempC;
    }
    @Override
    public double getRequiredTempC() {
        return requiredTempC;
    }
}
public class task32 {
    public static void main(String[] args) {
        CargoContainer[] containers = {
                new Electronics("Ноутбуки"),
                new Chemicals("Промислова хімія", 3),
                new FrozenFood("Заморожені овочі", -18),
                new Chemicals("Лабораторні реагенти", 6),
                new Electronics("Смартфони"),
                new FrozenFood("Заморожена риба", -20)
        };
        System.out.println("=== МИТНИЙ ТЕРМІНАЛ ===");
        for (CargoContainer cargo : containers) {
            System.out.println("\nПеревірка: " + cargo.getName());
            if (cargo instanceof HazardousCargo) {
                HazardousCargo hazardous = (HazardousCargo) cargo;
                System.out.println("Небезпечний вантаж!");
                System.out.println("Клас небезпеки: "
                        + hazardous.getHazardClass());
                System.out.println("Відправлено у спеціальний бокс.");
            } else if (cargo instanceof RefrigeratedCargo) {
                RefrigeratedCargo refrigerated =
                        (RefrigeratedCargo) cargo;
                System.out.println("Потрібне охолодження!");
                System.out.println("Необхідна температура: "
                        + refrigerated.getRequiredTempC() + "°C");
                System.out.println("Рефрижератор підключено до живлення.");
            } else {
                System.out.println("Звичайний вантаж.");
                System.out.println("Електроніку направлено на стандартний огляд.");
            }
        }
    }
}
