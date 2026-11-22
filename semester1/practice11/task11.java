package practice11;

public class task11 {

    public static Object[] growArrayManually(Object[] oldData) {
        int newCapacity = oldData.length + (oldData.length >> 1);
        Object[] newData = new Object[newCapacity];
        System.arraycopy(oldData, 0, newData, 0, oldData.length);
        return newData;
    }
    public static void main(String[] args) {
        Object[] oldData = new Object[10];
        for (int i = 0; i < oldData.length; i++) {
            oldData[i] = i + 1;
        }
        System.out.println("Старий масив:");
        System.out.println(java.util.Arrays.toString(oldData));
        Object[] newData = growArrayManually(oldData);
        newData[10] = 11;
        System.out.println("\nНовий масив після розширення:");
        System.out.println(java.util.Arrays.toString(newData));
        System.arraycopy(newData, 2, newData, 3, newData.length - 3);
        newData[2] = 99;
        System.out.println("\nМасив після вставки елемента 99 на індекс 2:");
        System.out.println(java.util.Arrays.toString(newData));
    }
}

