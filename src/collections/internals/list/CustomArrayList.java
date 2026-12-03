package collections.internals.list;

import java.util.Arrays;

public class CustomArrayList<T> {

    private Object[] arr;

    private int currentIndex = 0;

    private int initialCapacity;

    public CustomArrayList(int initialCapacity) {
        this.initialCapacity = initialCapacity;
        this.arr = new Object[initialCapacity];
    }

    public CustomArrayList() {
        this.initialCapacity = 10;
        this.arr = new Object[initialCapacity];
    }

    public boolean add(T t) {
        if (size() <= initialCapacity) {
            arr[currentIndex] = t;
            currentIndex++;
        } else {
            initialCapacity = (int) (initialCapacity * 1.5);
            arr = Arrays.copyOf(arr, initialCapacity);
            arr[currentIndex++] = t;
        }
        return true;
    }

    public boolean remove(int index) {
        for (int i = index; i < currentIndex - 1; i++) {
            arr[i] = arr[i + 1];
        }
        arr[currentIndex - 1] = null;
        currentIndex--;
        return false;
    }

    public T get(int index) {
        return (T) arr[index];
    }

    public int size() {
        return currentIndex;
    }

    public static void main(String[] args) {
        CustomArrayList<Integer> customArrayList = new CustomArrayList<>(10);
        customArrayList.add(10);
        customArrayList.add(20);
        customArrayList.add(30);
        System.out.println(Arrays.toString(customArrayList.arr));
        System.out.println(customArrayList.size());
        customArrayList.remove(1);
        System.out.println(customArrayList.size());
        System.out.println(Arrays.toString(customArrayList.arr));
    }
}
