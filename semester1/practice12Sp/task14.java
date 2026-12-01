package practice12Sp;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class task14 {
    public static void main(String[] args) {
        Set<MutableTag> set = new HashSet<>();
        MutableTag t = new MutableTag("java");
        set.add(t);
        System.out.println("До зміни:");
        System.out.println("contains(t): " + set.contains(t));
        t.setLabel("kotlin");
        System.out.println("\nПісля зміни:");
        System.out.println("contains(t): " + set.contains(t));
        System.out.println("remove(t): " + set.remove(t));
        System.out.println("size(): " + set.size());
        System.out.println("\nПравильне оновлення:");
        MutableTag safeTag = new MutableTag("java");
        set.add(safeTag);
        set.remove(safeTag);
        safeTag.setLabel("kotlin");
        set.add(safeTag);
        System.out.println("contains(safeTag): "
                + set.contains(safeTag));
        System.out.println("size(): " + set.size());
        System.out.println("Множина: " + set);
    }
}

class MutableTag {
    private String label;
    public MutableTag(String label) {
        this.label = label;
    }
    public void setLabel(String label) {
        this.label = label;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof MutableTag)) return false;
        MutableTag tag = (MutableTag) obj;
        return Objects.equals(label, tag.label);
    }
    @Override
    public int hashCode() {
        return Objects.hash(label);
    }
    @Override
    public String toString() {
        return "MutableTag{" +
                "label='" + label + '\'' +
                '}';
    }
}

