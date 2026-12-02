package practice11;
import java.util.ArrayList;
public class task21 {
    public static void manageTaskList(){
          ArrayList<String> tasks = new ArrayList<>();
        System.out.println("Список порожній: " + tasks.isEmpty());
        tasks.add("Вивчити Java");
        tasks.add("Зробити домашнє завдання");
        tasks.add("Прочитати лекцію");
        tasks.add("Повторити ArrayList");
        tasks.add("Підготуватися до контрольної");

        System.out.println("\nПочатковий список: " + tasks);
        tasks.add(0, "Терміново здати практичну");
        System.out.println("Після вставки: " + tasks);
        System.out.println("\nЗадача під індексом 2: " + tasks.get(2));
        tasks.set(2, "Зробити лабораторну роботу");
        System.out.println("Після оновлення: " + tasks);
        System.out.println("\nЧи є задача 'Вивчити Java'? "
                + tasks.contains("Вивчити Java"));
        tasks.remove("Прочитати лекцію");
        System.out.println("\nПісля видалення за назвою: " + tasks);
        tasks.remove(1);
        System.out.println("Після видалення за індексом: " + tasks);
        System.out.println("\nКількість задач: " + tasks.size());
        Object[] taskArray = tasks.toArray();
        System.out.println("Масив задач: ");
        for (Object task : taskArray) {
            System.out.println(task);
        }
        tasks.clear();
        System.out.println("\nСписок після очищення: " + tasks);
        System.out.println("Список порожній: " + tasks.isEmpty());
    }
    public static void main(String[] args) {
        manageTaskList();
     }
    }

