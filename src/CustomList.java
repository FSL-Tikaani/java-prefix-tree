public class CustomList<T> {
    private Object[] data;
    private int size;

    // Конструктор
    public CustomList() {
        try {
            data = new Object[10];
        } catch (Exception exception) {
            throw new RuntimeException("Failed to init storage", exception);
        }
        size = 0;
    }

    // Функция добавления элемента в список
    public void add(T element) {
        try {
            if (size == data.length) {
                grow();
            }
        } catch (Exception exception) {
            throw new RuntimeException("Failed to grow CustomList", exception);
        }

        try {
            data[size] = element;
            size++;
        } catch (Exception exception) {
            throw new RuntimeException("Failed to add element to CustomList", exception);
        }
    }

    // Функция для увеличения размера массива
    private void grow() {
        try {
            int newLength = data.length * 2;
            if (newLength <= 0) {
                throw new IllegalStateException("Array size overflow");
            }

            Object[] newData = new Object[newLength];
            System.arraycopy(data, 0, newData, 0, size);
            data = newData;

        } catch (OutOfMemoryError outOfMemoryError) {
            throw new RuntimeException("Not enough memory to grow", outOfMemoryError);
        } catch (Exception exception) {
            throw new RuntimeException("Error", exception);
        }
    }

    // Функция для получения значения по индексу
    @SuppressWarnings("unchecked")
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of range");
        }

        try {
            return (T) data[index];
        } catch (Exception exception) {
            throw new RuntimeException("Error", exception);
        }
    }
    // Функция для получения размера списка
    public int getSize() {
        return size;
    }
}
