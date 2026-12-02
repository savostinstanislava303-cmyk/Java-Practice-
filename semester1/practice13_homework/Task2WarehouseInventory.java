package practice13_homework;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
class Product {
    private String sku;
    private String name;
    private double price;
    public Product(String sku, String name, double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Ціна повинна бути більшою за 0");
        }
        this.sku = sku;
        this.name = name;
        this.price = price;
    }
    public String getSku() {
        return sku;
    }
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    @Override
    public String toString() {
        return name + " (" + sku + "), ціна: " + price + " грн";
    }
}
class Warehouse {
    private HashMap<String, Product> catalog = new HashMap<>();
    private HashMap<String, Integer> stock = new HashMap<>();
    public boolean addProduct(Product p, int initialQty) {
        if (p == null || initialQty < 0 || catalog.containsKey(p.getSku())) {
            return false;
        }
        catalog.put(p.getSku(), p);
        stock.put(p.getSku(), initialQty);
        return true;
    }
    public boolean restock(String sku, int amount) {
        if (!catalog.containsKey(sku) || amount <= 0) {
            return false;
        }
        int currentQty = stock.getOrDefault(sku, 0);
        stock.put(sku, currentQty + amount);
        return true;
    }
    public boolean sell(String sku, int qty) {
        int currentQty = stock.getOrDefault(sku, 0);
        if (qty <= 0 || !catalog.containsKey(sku) || currentQty < qty) {
            return false;
        }
        stock.put(sku, currentQty - qty);
        return true;
    }
    public int removeOutOfStock() {
        Iterator<Map.Entry<String, Integer>> it =
                stock.entrySet().iterator();
        int removedCount = 0;
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() == 0) {
                String sku = entry.getKey();
                it.remove();
                catalog.remove(sku);
                removedCount++;
            }
        }
        return removedCount;
    }
    public double getTotalInventoryValue() {
        double total = 0;
        for (Map.Entry<String, Integer> entry : stock.entrySet()) {
            String sku = entry.getKey();
            int qty = entry.getValue();
            Product product = catalog.get(sku);
            total += product.getPrice() * qty;
        }
        return total;
    }
    public HashMap<String, Integer> getStockCopy() {
        return new HashMap<>(stock);
    }
}
public class Task2WarehouseInventory {
    public static void main(String[] args) {
        Warehouse warehouse = new Warehouse();
        Product p1 = new Product("SKU-1", "Ноутбук Lenovo", 28000.0);
        Product p2 = new Product("SKU-2", "Мишка Logitech", 1200.0);
        Product p3 = new Product("SKU-3", "Клавіатура Keychron", 3500.0);
        Product p4 = new Product("SKU-4", "Кабель USB-C", 250.0);
        warehouse.addProduct(p1, 3);
        warehouse.addProduct(p2, 5);
        warehouse.addProduct(p3, 2);
        warehouse.addProduct(p4, 4);
        System.out.println("================ 📦 СКЛАД ТОВАРІВ (WAREHOUSE) ================");
        System.out.printf("Початкова вартість складу (4 позиції): %.2f грн%n",
                warehouse.getTotalInventoryValue());
        System.out.println("\n--- Операції руху товарів ---");
        warehouse.restock("SKU-2", 3);
        System.out.println("➕ Поповнення SKU-2 (+3 шт.) -> залишок: "
                + warehouse.getStockCopy().get("SKU-2"));

        warehouse.sell("SKU-1", 1);
        System.out.println("✅ Продаж SKU-1 (-1 шт.)     -> залишок: "
                + warehouse.getStockCopy().get("SKU-1"));
        warehouse.sell("SKU-3", 2);
        System.out.println("✅ Продаж SKU-3 (-2 шт.)     -> залишок: "
                + warehouse.getStockCopy().get("SKU-3"));

        if (!warehouse.sell("SKU-4", 10)) {
            System.out.println("⚠️ Відхилено продаж SKU-4 (10 шт.) — на складі лише 4 шт.!");
        }
        warehouse.sell("SKU-4", 4);
        System.out.println("✅ Продаж SKU-4 (-4 шт.)     -> залишок: "
                + warehouse.getStockCopy().get("SKU-4"));

        System.out.println("\n--- Очищення нульових залишків через Iterator ---");
        int removed = warehouse.removeOutOfStock();
        System.out.println("🗑️ Видалено позицій із залишком 0: "
                + removed + " (SKU-3, SKU-4)");

        HashMap<String, Integer> stockCopy = warehouse.getStockCopy();
        System.out.println("• Активних позицій залишилось: " + stockCopy.size());
        System.out.printf("• %s (%s): %d шт. x %.2f = %.2f грн%n",
                p1.getSku(), p1.getName(), stockCopy.get("SKU-1"),
                p1.getPrice(), stockCopy.get("SKU-1") * p1.getPrice());
        System.out.printf("• %s (%s): %d шт. x %.2f = %.2f грн%n",
                p2.getSku(), p2.getName(), stockCopy.get("SKU-2"),
                p2.getPrice(), stockCopy.get("SKU-2") * p2.getPrice());
        System.out.printf("💰 Підсумкова вартість складу: %.2f грн%n",
                warehouse.getTotalInventoryValue());
        System.out.println("==============================================================");
    }
}
