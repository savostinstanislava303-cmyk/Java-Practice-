package practice11;

import java.util.ArrayList;
public class homework2 {
    static class CustomArrayCapacityEmulator<E> {
        private static final int DEFAULT_CAPACITY = 10;
        private Object[] elementData;
        private int size = 0;
        private int resizeCount = 0;
        private int totalElementsCopied = 0;
        public CustomArrayCapacityEmulator() {
            elementData = new Object[DEFAULT_CAPACITY];
        }
        private void ensureCapacityInternal() {
            if (size == elementData.length) {
                int oldCapacity = elementData.length;
                int newCapacity = oldCapacity + (oldCapacity >> 1);
                Object[] newBuffer = new Object[newCapacity];
                System.arraycopy(
                        elementData, 0,
                        newBuffer, 0,
                        size
                );
                elementData = newBuffer;
                resizeCount++;
                totalElementsCopied += size;
                System.out.println(
                        "  [GROW #" + resizeCount + "] " +
                        "Ємність: " + oldCapacity +
                        " -> " + newCapacity +
                        " (скопійовано " + size + " ел.)"
                );
            }
        }
        public void add(E element) {
            ensureCapacityInternal();
            elementData[size++] = element;
        }
        public void add(int index, E element) {
            if (index < 0 || index > size) {
                throw new IndexOutOfBoundsException(
                        "Неправильний індекс: " + index
                );
            }
            ensureCapacityInternal();
            int elementsToMove = size - index;
            System.arraycopy(
                    elementData,
                    index,
                    elementData,
                    index + 1,
                    elementsToMove
            );
            elementData[index] = element;
            size++;
        }
        @SuppressWarnings("unchecked")
        public E remove(int index) {
            checkIndex(index);
            E oldValue = (E) elementData[index];
            int numMoved = size - index - 1;
            if (numMoved > 0) {
                System.arraycopy(
                        elementData,
                        index + 1,
                        elementData,
                        index,
                        numMoved
                );
            }
            elementData[--size] = null;
            return oldValue;
        }
        @SuppressWarnings("unchecked")
        public E get(int index) {
            checkIndex(index);
            return (E) elementData[index];
        }
        @SuppressWarnings("unchecked")
        public E set(int index, E element) {
            checkIndex(index);
            E oldValue = (E) elementData[index];
            elementData[index] = element;
            return oldValue;
        }
        private void checkIndex(int index) {
            if (index < 0 || index >= size) {
                throw new IndexOutOfBoundsException(
                        "Індекс: " + index +
                        ", розмір списку: " + size
                );
            }
        }
        public int size() {
            return size;
        }
        public int getCapacity() {
            return elementData.length;
        }
        public int getResizeCount() {
            return resizeCount;
        }
        public int getTotalElementsCopied() {
            return totalElementsCopied;
        }
        public void trimToSize() {
            if (size < elementData.length) {
                int oldCapacity = elementData.length;
                Object[] newBuffer = new Object[size];
                System.arraycopy(
                        elementData,
                        0,
                        newBuffer,
                        0,
                        size
                );
                elementData = newBuffer;
                System.out.println(
                        "  -> Буфер Object[" + oldCapacity +
                        "] стиснуто до Object[" + size + "]"
                );
            }
        }
    }
    public static void main(String[] args) {
        System.out.println(
                "================ ЕМУЛЯТОР ВНУТРІШНЬОЇ БУДОВИ ARRAYLIST ================"
        );
        var emulator = new CustomArrayCapacityEmulator<String>();
        System.out.println("\n[ІНІЦІАЛІЗАЦІЯ]:");
        System.out.println(
                "Створено CustomArrayCapacityEmulator<String>"
        );
        System.out.println(
                "size = " + emulator.size() +
                " | capacity = " + emulator.getCapacity()
        );
        ArrayList<String> exampleList = new ArrayList<>();
        var raw = new ArrayList<>();
        raw.add("Java");
        raw.add(123);
        System.out.println(
                "\nПриклад ArrayList<Object>: " + raw
        );
        System.out.println(
                "\n--- Додавання 35 елементів у список ---"
        );
        for (int i = 1; i <= 35; i++) {
            emulator.add("Block-" + i);
        }
        System.out.println(
                "\nСтан після додавання 35 елементів:"
        );
        System.out.println(
                "size = " + emulator.size() +
                " | capacity = " + emulator.getCapacity() +
                " | Вільний резерв: " +
                (emulator.getCapacity() - emulator.size())
        );
        System.out.println(
                "\n--- Тестування вставки та видалення ---"
        );
        emulator.add(0, "HEADER");
        System.out.println(
                "  -> Вставлено HEADER на індекс 0"
        );
        String removed = emulator.remove(5);
        System.out.println(
                "  -> Видалено елемент " + removed +
                " з індексу 5"
        );
        System.out.println(
                "  -> Поточний стан:"
        );
        System.out.println(
                "size = " + emulator.size() +
                " | capacity = " + emulator.getCapacity()
        );
        System.out.println(
                "Перший елемент: " + emulator.get(0)
        );
        System.out.println(
                "Останній елемент: " +
                emulator.get(emulator.size() - 1)
        );
        System.out.println(
                "\n--- Статистика перед trimToSize() ---"
        );
        System.out.println(
                "Кількість розширень: " +
                emulator.getResizeCount()
        );
        System.out.println(
                "Скопійовано елементів: " +
                emulator.getTotalElementsCopied()
        );
        System.out.println(
                "\n--- Оптимізація пам'яті trimToSize() ---"
        );
        emulator.trimToSize();
        System.out.println(
                "\n--- ФІНАЛЬНА ТЕЛЕМЕТРІЯ ---"
        );
        System.out.println(
                "size = " + emulator.size()
        );
        System.out.println(
                "capacity = " + emulator.getCapacity()
        );
        System.out.println(
                "Кількість розширень = " +
                emulator.getResizeCount()
        );
        System.out.println(
                "Загальна кількість скопійованих елементів = " +
                emulator.getTotalElementsCopied()
        );
        System.out.println(
                "===================================================="
        );
    }
}
