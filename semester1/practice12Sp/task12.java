package practice12Sp;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class task12 {
    public static void main(String[] args) {
        Set<BrokenPoint2D> brokenSet = new HashSet<>();
        brokenSet.add(new BrokenPoint2D(0, 0));
        brokenSet.add(new BrokenPoint2D(3, 4));
        brokenSet.add(new BrokenPoint2D(0, 0));
        brokenSet.add(new BrokenPoint2D(3, 4));
        Set<ValidPoint2D> validSet = new HashSet<>();
        validSet.add(new ValidPoint2D(0, 0));
        validSet.add(new ValidPoint2D(3, 4));
        validSet.add(new ValidPoint2D(0, 0));
        validSet.add(new ValidPoint2D(3, 4));
        System.out.println("BrokenPoint2D size: " + brokenSet.size());
        System.out.println("ValidPoint2D size: " + validSet.size());
        System.out.println("Contains (3, 4): "
                + validSet.contains(new ValidPoint2D(3, 4)));
        System.out.println("BrokenSet: " + brokenSet);
        System.out.println("ValidSet: " + validSet);
    }
}
class BrokenPoint2D {
    private final int x;
    private final int y;
    public BrokenPoint2D(int x, int y) {
        this.x = x;
        this.y = y;
    }
}
class ValidPoint2D {
    private final int x;
    private final int y;
    public ValidPoint2D(int x, int y) {
        this.x = x;
        this.y = y;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ValidPoint2D)) return false;
        ValidPoint2D point = (ValidPoint2D) obj;
        return x == point.x && y == point.y;
    }
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}

