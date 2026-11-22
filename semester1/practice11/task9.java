package practice11;
import java.util.ArrayList;
public class task9 {
    public static void main(String[] args) {
        String[] fixedArray = new String[3];
        fixedArray[0] = "Київ";
        fixedArray[1] = "Львів";
        fixedArray[2] = "Одеса";
        System.out.println("Звичайний масив:");
        for (String city : fixedArray) {
            System.out.println(city);
        }
        try {
            fixedArray[3] = "Луцьк";
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Помилка: масив не може вмістити четверте місто!");
        }
        ArrayList<String> dynamicList = new ArrayList<>();
        dynamicList.add("Київ");
        dynamicList.add("Львів");
        dynamicList.add("Одеса");
        dynamicList.add("Луцьк");
        dynamicList.add("Донецьк");
        System.out.println("\nArrayList після додавання міст:");
        System.out.println(dynamicList);
        dynamicList.add(1, "Вінниця");
        System.out.println("\nArrayList після вставлення міста:");
        System.out.println(dynamicList);
        dynamicList.remove(0);
        System.out.println("\nArrayList після видалення першого елемента:");
        System.out.println(dynamicList);

        System.out.println("\nРозмір звичайного масиву: " + fixedArray.length);
        System.out.println("Розмір ArrayList: " + dynamicList.size());
    }
}
