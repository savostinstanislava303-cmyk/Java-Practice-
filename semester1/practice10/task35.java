package practice10;

interface MetricSpaceElement {
    double distanceTo(MetricSpaceElement other);
    double getNorm();
}
public final class task35 implements MetricSpaceElement {
    private final double x;
    private final double y;
    private final double z;
    public task35(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    @Override
    public double distanceTo(MetricSpaceElement other) {
        if (!(other instanceof task35)) {
            throw new IllegalArgumentException(
                    "Unsupported element type"
            );
        }
      task35 vector = (task35) other;
        double dx = this.x - vector.x;
        double dy = this.y - vector.y;
        double dz = this.z - vector.z;
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }
    @Override
    public double getNorm() {
        return Math.sqrt(x * x + y * y + z * z);
    }
    @Override
    public String toString() {
        return "(" + x + ", " + y + ", " + z + ")";
    }
    public static void main(String[] args) {
        System.out.println("=== IMMUTABLE VECTOR 3D ===");
        task35 vector1 =
                new task35(3, 4, 0);
        task35 vector2 =
                new task35(0, 0, 0);
        System.out.println("Вектор 1: " + vector1);
        System.out.println("Вектор 2: " + vector2);
        MetricSpaceElement element1 = vector1;
        MetricSpaceElement element2 = vector2;
        System.out.println("\n=== POLYMORPHISM ===");
        System.out.println("Норма першого вектора: "
                + element1.getNorm());
        System.out.println("Норма другого вектора: "
                + element2.getNorm());
        System.out.println("Відстань між векторами: "
                + element1.distanceTo(element2));
        MetricSpaceElement[] elements = {
                vector1,
                vector2,
                new task35(1, 2, 2)
        };
        System.out.println("\n=== ARRAY POLYMORPHISM ===");
        for (MetricSpaceElement element : elements) {
            System.out.println(
                    element + " | Норма: " + element.getNorm()
            );
        }
    }
}
