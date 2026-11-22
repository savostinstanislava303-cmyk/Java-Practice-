package practice10;

interface Taxable {
    double getBaseSalary();
}
interface BonusEligible {
    double calculateQuarterBonus();
}
interface MedicalInsured {
    double getInsuranceCoverage();
}
abstract class AbstractWorker implements Taxable {
    protected String name;
    protected double baseSalary;
    public AbstractWorker(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }
    @Override
    public double getBaseSalary() {
        return baseSalary;
    }
}
class FullTimeDeveloper extends AbstractWorker
        implements BonusEligible, MedicalInsured {
    public FullTimeDeveloper(String name, double salary) {
        super(name, salary);
    }
    @Override
    public double calculateQuarterBonus() {
        return baseSalary * 0.15;
    }
    @Override
    public double getInsuranceCoverage() {
        return 50000;
    }
}
class FopContractor extends AbstractWorker implements BonusEligible {
    public FopContractor(String name, double salary) {
        super(name, salary);
    }
    @Override
    public double calculateQuarterBonus() {
        return baseSalary * 0.10;
    }
}
class InternStudent extends AbstractWorker {
    public InternStudent(String name, double salary) {
        super(name, salary);
    }
}
public class task27{
    public static void auditStaff(AbstractWorker[] staff) {
        double totalSalary = 0;
        double totalBonus = 0;
        int insuredCount = 0;
        for (AbstractWorker worker : staff) {
            if (worker instanceof Taxable t) {
                totalSalary += t.getBaseSalary();
            }
            if (worker instanceof BonusEligible b) {
                totalBonus += b.calculateQuarterBonus();
            }
            if (worker instanceof MedicalInsured) {
                insuredCount++;
            }
        }
        System.out.println("=== Звіт податкового аудитора ===");
        System.out.println("Базовий фонд зарплати: " + totalSalary);
        System.out.println("Сума квартальних премій: " + totalBonus);
        System.out.println("Кількість застрахованих осіб: " + insuredCount);
    }
    public static void main(String[] args) {
        AbstractWorker[] staff = {
                new FullTimeDeveloper("Олексій", 30000),
                new FopContractor("Марія", 20000),
                new InternStudent("Андрій", 10000),
                new FullTimeDeveloper("Ірина", 40000)
        };
        auditStaff(staff);
    }
}
