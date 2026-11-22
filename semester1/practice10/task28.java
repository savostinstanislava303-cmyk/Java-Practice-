package practice10;

abstract class ShipModule {
    protected String name;
    protected boolean damaged;
    public ShipModule(String name, boolean damaged) {
        this.name = name;
        this.damaged = damaged;
    }
    public String getName() {
        return name;
    }
    public boolean isDamaged() {
        return damaged;
    }
}
class ShieldGenerator extends ShipModule {
    public ShieldGenerator(String name, boolean damaged) {
        super(name, damaged);
    }
    public void rechargeShields(int megajoules) {
        System.out.println("Зарядка щитів на " + megajoules + " МДж.");
    }
}
class WarpDrive extends ShipModule {
    private boolean antimatterSafe;
    public WarpDrive(String name, boolean damaged, boolean antimatterSafe) {
        super(name, damaged);
        this.antimatterSafe = antimatterSafe;
    }
    public boolean checkAntimatterContainment() {
        return antimatterSafe;
    }
}
class LifeSupportModule extends ShipModule {
    private double oxygenPercent;
    public LifeSupportModule(String name, boolean damaged, double oxygenPercent) {
        super(name, damaged);
        this.oxygenPercent = oxygenPercent;
    }
    public double getOxygenPercent() {
        return oxygenPercent;
    }
}
public class task28 {
    public static void runShipInspection(ShipModule[] modules) {
        for (ShipModule module : modules) {
            System.out.println("\nПеревірка модуля: " + module.getName());
            if (module.isDamaged()) {
                System.out.println("УВАГА: модуль пошкоджений!");
            } else {
                System.out.println("Стан модуля: справний.");
            }
            if (module instanceof ShieldGenerator shield) {
                shield.rechargeShields(500);
            }
            else if (module instanceof WarpDrive warp) {
                if (warp.checkAntimatterContainment()) {
                    System.out.println("Антиматерію надійно ізольовано.");
                } else {
                    System.out.println("ПОПЕРЕДЖЕННЯ: проблема з ізоляцією антиматерії!");
                }
            }
            else if (module instanceof LifeSupportModule lifeSupport) {
                System.out.println(
                        "Рівень кисню: " + lifeSupport.getOxygenPercent() + "%"
                );
            }
        }
    }
    public static void main(String[] args) {
        ShipModule[] modules = {
                new ShieldGenerator("Генератор щитів", false),
                new WarpDrive("Двигун викривлення", false, true),
                new LifeSupportModule("Система життєзабезпечення", true, 87.5)
        };
        runShipInspection(modules);
    }
}
