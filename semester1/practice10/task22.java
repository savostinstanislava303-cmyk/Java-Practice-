package practice10;

abstract class AbstractMilitaryUnit {
    private final String unitName;
    protected int hp;
    public AbstractMilitaryUnit(String unitName, int hp) {
        this.unitName = unitName;
        this.hp = hp;
    }
    public String getUnitName() {
        return unitName;
    }
    public int getHp() {
        return hp;
    }
    public abstract int getMoveSpeed();
}
interface RangedAttacker {
    int getAttackRange();
    int fireShot();
}
interface FieldHealer {
    int healAlly();
}
class HeavySniper extends AbstractMilitaryUnit
        implements RangedAttacker {
    private final int attackRange;
    public HeavySniper(String unitName, int hp, int attackRange) {
        super(unitName, hp);
        this.attackRange = attackRange;
    }
    @Override
    public int getMoveSpeed() {
        return 3;
    }
    @Override
    public int getAttackRange() {
        return attackRange;
    }
    @Override
    public int fireShot() {
        return 50;
    }
}
class CombatMedic extends AbstractMilitaryUnit
        implements FieldHealer {
    public CombatMedic(String unitName, int hp) {
        super(unitName, hp);
    }
    @Override
    public int getMoveSpeed() {
        return 5;
    }
    @Override
    public int healAlly() {
        return 30;
    }
}
class PaladinCaptain extends AbstractMilitaryUnit
        implements RangedAttacker, FieldHealer {
    private final int attackRange;
    public PaladinCaptain(String unitName, int hp, int attackRange) {
        super(unitName, hp);
        this.attackRange = attackRange;
    }
    @Override
    public int getMoveSpeed() {
        return 4;
    }
    @Override
    public int getAttackRange() {
        return attackRange;
    }
    @Override
    public int fireShot() {
        return 40;
    }
    @Override
    public int healAlly() {
        return 25;
    }
}
public class task22 {
    public static void main(String[] args) {
        HeavySniper sniper =
                new HeavySniper("Heavy Sniper", 100, 10);
        CombatMedic medic =
                new CombatMedic("Combat Medic", 120);
        PaladinCaptain paladin =
                new PaladinCaptain("Paladin Captain", 150, 6);
        System.out.println("Важкий снайпер:");
        System.out.println("Назва: " + sniper.getUnitName());
        System.out.println("HP: " + sniper.getHp());
        System.out.println("Швидкість руху: " + sniper.getMoveSpeed());
        System.out.println("Дальність атаки: " + sniper.getAttackRange());
        System.out.println("\nБойовий медик:");
        System.out.println("Назва: " + medic.getUnitName());
        System.out.println("HP: " + medic.getHp());
        System.out.println("Швидкість руху: " + medic.getMoveSpeed());
        System.out.println("\nКапітан-паладин:");
        System.out.println("Назва: " + paladin.getUnitName());
        System.out.println("HP: " + paladin.getHp());
        System.out.println("Швидкість руху: " + paladin.getMoveSpeed());
        System.out.println("Дальність атаки: " + paladin.getAttackRange());
    }
}

