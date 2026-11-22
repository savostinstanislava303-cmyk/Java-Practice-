package practice11;
import java.util.ArrayList;
public class task12 {
    public static void main(String[] args){
        ArrayList<String> pipeline = new ArrayList<>();
         pipeline.add("Compile");
         pipeline.add("Package");
         pipeline.add("Deploy");
  System.out.println("Початковий список:");
        System.out.println(pipeline);
        System.out.println("Кількість етапів: " + pipeline.size());
        pipeline.add(0, "Checkout Git");
        System.out.println("\nПісля вставки Checkout Git:");
        System.out.println(pipeline);
        System.out.println("Кількість етапів: " + pipeline.size());
        pipeline.add(2, "Run Unit Tests");
        System.out.println("\nПісля вставки Run Unit Tests:");
        System.out.println(pipeline);
        System.out.println("Кількість етапів: " + pipeline.size());
    }

}
