package practice10;

abstract class AbstractCombatUnit {
    private final String name;
    protected int hp;
    public AbstractCombatUnit(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }
    public String getName() {
        return name;
    }
    public final boolean isAlive() {
        return hp > 0;
    }
    public abstract int calculateDamage();
}
interface CriticalStriker {
    double getCritMultiplier();
}
interface SelfRegenerating {
    int regenerateHp();
}
interface ShieldBearer {
    int absorbDamage(int incoming);
}
class BerserkerAssasin extends AbstractCombatUnit implements CriticalStriker {
    public BerserkerAssasin(String name, int hp) {
        super(name, hp);
    }
    @Override
    public int calculateDamage() {
        return 25;
    }
    @Override
    public double getCritMultiplier() {
        return 2.0;
    }
}
class TrollWarlord extends AbstractCombatUnit
        implements CriticalStriker, SelfRegenerating {
    public TrollWarlord(String name, int hp) {
        super(name, hp);
    }
    @Override
    public int calculateDamage() {
        return 20;
    }
    @Override
    public double getCritMultiplier() {
        return 1.5;
    }
    @Override
    public int regenerateHp() {
        return 10;
    }
}
class RoyalPaladin extends AbstractCombatUnit
        implements ShieldBearer, SelfRegenerating {
    public RoyalPaladin(String name, int hp) {
        super(name, hp);
    }
    @Override
    public int calculateDamage() {
        return 15;
    }
    @Override
    public int regenerateHp() {
        return 15;
    }

    @Override
    public int absorbDamage(int incoming) {
        return incoming / 2;
    }
}
public class task39 {
    public static void main(String[] args) {
        AbstractCombatUnit[] units = {
                new BerserkerAssasin("Берсерк", 100),
                new TrollWarlord("Троль", 120),
                new RoyalPaladin("Паладин", 110)
        };
        for (int round = 1; round <= 3; round++) {
            System.out.println("\n===== РАУНД " + round + " =====");
            for (int i = 0; i < units.length; i++) {
                AbstractCombatUnit attacker = units[i];
                AbstractCombatUnit defender = units[(i + 1) % units.length];
                if (!attacker.isAlive() || !defender.isAlive()) {
                    continue;
                }
                System.out.println("\n" + attacker.getName() + " готується до бою.");
                if (attacker instanceof SelfRegenerating reg) {
                    int healing = reg.regenerateHp();
                    attacker.hp += healing;
                    System.out.println(attacker.getName()
                            + " відновив " + healing + " HP.");
                }
                int damage = attacker.calculateDamage();
                if (attacker instanceof CriticalStriker crit) {
                    damage = (int) (damage * crit.getCritMultiplier());
                    System.out.println("Критичний удар!");
                }
                System.out.println(attacker.getName()
                        + " атакує " + defender.getName()
                        + " на " + damage + " шкоди.");
                if (defender instanceof ShieldBearer shield) {
                    damage = shield.absorbDamage(damage);
                    System.out.println(defender.getName()
                            + " заблокував частину шкоди.");
                }
                defender.hp -= damage;
                if (defender.hp < 0) {
                    defender.hp = 0;
                }
                System.out.println(defender.getName()
                        + " залишилося HP: " + defender.hp);
                if (!defender.isAlive()) {
                    System.out.println(defender.getName() + " переможений!");
                }
            }
        }
        System.out.println("\n===== РЕЗУЛЬТАТ БОЮ =====");
        for (AbstractCombatUnit unit : units) {
            System.out.println(unit.getName()
                    + ": " + unit.hp + " HP"
                    + (unit.isAlive() ? " (живий)" : " (переможений)"));
        }
    }
}

