package practice13_homework;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

abstract class Shape {
    private String id;
    private String color;
    public Shape(String id, String color) {
        this.id = id;
        this.color = color;
    }
    public String getId() {
        return id;
    }
    public String getColor() {
        return color;
    }
    public abstract String getType();
    public abstract double getArea();
    @Override
    public String toString() {
        return getType() + " [" + color
                + ", площа = " + String.format("%.2f", getArea()) + "]";
    }
}
class Circle extends Shape {
    private double radius;
    public Circle(String id, String color, double radius) {
        super(id, color);
        if (radius <= 0) {
            throw new IllegalArgumentException("Радіус повинен бути більшим за 0");
        }
        this.radius = radius;
    }
    @Override
    public String getType() {
        return "Коло";
    }
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
}
class Rectangle extends Shape {
    private double width;
    private double height;
    public Rectangle(String id, String color, double width, double height) {
        super(id, color);
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException(
                    "Ширина та висота повинні бути більшими за 0");
        }
        this.width = width;
        this.height = height;
    }
    @Override
    public String getType() {
        return "Прямокутник";
    }
    @Override
    public double getArea() {
        return width * height;
    }
}
class ShapeRegistry {
    private HashMap<String, Shape> shapesById = new HashMap<>();
    public boolean addShape(Shape s) {
        if (s == null || shapesById.containsKey(s.getId())) {
            return false;
        }
        shapesById.put(s.getId(), s);
        return true;
    }
    public Shape findById(String id) {
        return shapesById.get(id);
    }
    public int removeSmallShapes(double minArea) {
        Iterator<Map.Entry<String, Shape>> it =
                shapesById.entrySet().iterator();

        int removedCount = 0;
        while (it.hasNext()) {
            Map.Entry<String, Shape> entry = it.next();

            if (entry.getValue().getArea() < minArea) {
                it.remove();
                removedCount++;
            }
        }
        return removedCount;
    }
    public double getTotalArea() {
        double total = 0;
        for (Shape shape : shapesById.values()) {
            total += shape.getArea();
        }
        return total;
    }
    public HashMap<String, Double> getAreaByType() {
        HashMap<String, Double> areaByType = new HashMap<>();
        for (Shape shape : shapesById.values()) {
            String type = shape.getType();
            double area = shape.getArea();
            areaByType.put(
                    type,
                    areaByType.getOrDefault(type, 0.0) + area
            );
        }
        return areaByType;
    }
    public HashMap<String, Integer> countByColor() {
        HashMap<String, Integer> countByColor = new HashMap<>();

        for (Shape shape : shapesById.values()) {
            String color = shape.getColor();

            countByColor.put(
                    color,
                    countByColor.getOrDefault(color, 0) + 1
            );
        }
        return countByColor;
    }
    public HashMap<String, Shape> getShapesCopy() {
        return new HashMap<>(shapesById);
    }
}
public class Task3GeometryRegistry {
    public static void main(String[] args) {
        ShapeRegistry registry = new ShapeRegistry();
        System.out.println("================ 📐 РЕЄСТР ГЕОМЕТРИЧНИХ ФІГУР ================");
        registry.addShape(new Circle("C-1", "Синій", 3.0));
        registry.addShape(new Circle("C-2", "Червоний", 1.5));
        registry.addShape(new Rectangle("R-1", "Синій", 5.0, 4.0));
        registry.addShape(new Rectangle("R-2", "Зелений", 2.0, 3.0));
        registry.addShape(new Rectangle("R-3", "Червоний", 6.0, 3.0));
        boolean added = registry.addShape(
                new Circle("C-1", "Жовтий", 10.0)
        );
        if (!added) {
            System.out.println(
                    "⚠️ Відхилено дублікат ID: C-1 вже існує в реєстрі!"
            );
        }
        System.out.printf("До очищення: %d фігур | Загальна площа: %.2f%n",
                registry.getShapesCopy().size(),
                registry.getTotalArea());
        Shape found = registry.findById("R-1");
        if (found != null) {
            System.out.println("Пошук за ID \"R-1\": " + found);
        }
        System.out.println("\n--- Очищення малих фігур (площа < 10.0) через Iterator ---");
        int removed = registry.removeSmallShapes(10.0);
        System.out.println("🗑️ Видалено фігур: "
                + removed + " (C-2, R-2)");
        System.out.printf("Залишилось фігур: %d | Загальна площа: %.2f%n",
                registry.getShapesCopy().size(),
                registry.getTotalArea());

        System.out.println("\n--- Зведена аналітика (HashMap) ---");
        System.out.println("Площа за типом: " + registry.getAreaByType());
        System.out.println("Кількість кольорів: " + registry.countByColor());
        System.out.println("==============================================================");
    }
}
