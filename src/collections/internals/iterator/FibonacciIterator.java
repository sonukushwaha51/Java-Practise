package collections.internals.iterator;

import java.util.Iterator;

public class FibonacciIterator<T> implements Iterator<T> {

    private int currentIndex = 0;

    private int size;

    private Integer firstValue = 0;

    private Integer secondValue = 1;

    public FibonacciIterator(int size) {
        this.size = size;
    }

    @Override
    public boolean hasNext() {
        return currentIndex < size;
    }

    @Override
    public T next() {
        T t;
        if (currentIndex == 0) {
            t = (T) firstValue;
            currentIndex++;
        } else if (currentIndex == 1) {
            t = (T) secondValue;
            currentIndex++;
        } else {
            Integer num = firstValue + secondValue;
            t = (T) num;
            firstValue = secondValue;
            secondValue = num;
            currentIndex++;
        }
        return t;
    }

    public static void main(String[] args) {
        Iterator<Integer> iterator = new FibonacciIterator<>(8);
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
