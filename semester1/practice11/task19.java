package practice11;
import java.util.ArrayList;
public class task19 {
        public static void main(String[] args) {
            ArrayList<String> cart = new ArrayList<>();
            System.out.println("Початковий стан кошика:");
            System.out.println("isEmpty(): " + cart.isEmpty());
            System.out.println("size(): " + cart.size());
            cart.add("Milk");
            cart.add("Bread");
            cart.add("Cheese");
            cart.add("Apples");
            System.out.println("\nПісля додавання товарів:");
            System.out.println("Кошик: " + cart);
            System.out.println("isEmpty(): " + cart.isEmpty());
            System.out.println("size(): " + cart.size());
            cart.clear();
            System.out.println("\nПісля оформлення замовлення:");
            System.out.println("Кошик: " + cart);
            System.out.println("isEmpty(): " + cart.isEmpty());
            System.out.println("size(): " + cart.size());
        }
    }
