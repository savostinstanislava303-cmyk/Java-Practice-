package practice11;

public class task14 {
    public static void main(String[] args) {
        SimpleArrayList list = new SimpleArrayList();
        for (int i = 1; i <= 12; i++) {
            list.add("Element " + i);
        }
        System.out.println("Кількість елементів (size): " + list.size());
        System.out.println("Ємність масиву (capacity): " + list.getCapacity());
        System.out.println("\nЕлементи списку:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }
}
class SimpleArrayList {
    private Object[] data = new Object[10];
    private int size = 0;
    public void add(Object element) {
        if (size == data.length) {
            int newCapacity = data.length + data.length / 2;
            Object[] newData = new Object[newCapacity];
            System.arraycopy(data, 0, newData, 0, size);
            data = newData;
        }
        data[size++] = element;
    }
    public Object get(int index) {
        return data[index];
    }
    public int size() {
        return size;
    }
    public int getCapacity() {
        return data.length;
    }
}
