package practice12Sp;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class task16 {
    public static void main(String[] args) {
        IntVector2D[] vectors = {
                new IntVector2D(1, 0),
                new IntVector2D(0, 1),
                new IntVector2D(1, 1),
                new IntVector2D(2, 0),
                new IntVector2D(0, 2),
                new IntVector2D(1, 0),
                new IntVector2D(-1, 1),
                new IntVector2D(0, 0),
                new IntVector2D(0, 1)
        };
        Set<IntVector2D> vectorSet = new HashSet<>();
        for (IntVector2D vector : vectors) {
            vectorSet.add(vector);
        }
        System.out.println("Унікальні вектори:");
        for (IntVector2D vector : vectorSet) {
            System.out.println(vector);
        }
        System.out.println("\nПерпендикулярні пари:");
        IntVector2D[] uniqueVectors =
                vectorSet.toArray(new IntVector2D[0]);
        for (int i = 0; i < uniqueVectors.length; i++) {
            for (int j = i + 1; j < uniqueVectors.length; j++) {
                IntVector2D first = uniqueVectors[i];
                IntVector2D second = uniqueVectors[j];
                if (first.norm() == 0 || second.norm() == 0) {
                    continue;
                }
                if (first.dotProduct(second) == 0) {
                    System.out.println(first + " ⟂ " + second);
                }
            }
        }
    }
}
final class IntVector2D {
    private final int dx;
    private final int dy;
    public IntVector2D(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }
    public int dotProduct(IntVector2D other) {
        return this.dx * other.dx + this.dy * other.dy;
    }
    public double norm() {
        return Math.sqrt(dx * dx + dy * dy);
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof IntVector2D)) return false;
        IntVector2D vector = (IntVector2D) obj;
        return dx == vector.dx && dy == vector.dy;
    }
    @Override
    public int hashCode() {
        return Objects.hash(dx, dy);
    }
    @Override
    public String toString() {
        return "Vector(" + dx + ", " + dy + ")";
    }
}

