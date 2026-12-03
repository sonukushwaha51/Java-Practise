package collections.internals.iterator;

import java.util.*;
public class BatchIterator<T> implements Iterator<List<T>> {

    private List<T> list;
    private int batchSize;

    private int currentIndex = 0;

    public BatchIterator(List<T> list, int batchSize) {
        this.list = list;
        this.batchSize = batchSize;
    }

    @Override
    public boolean hasNext() {
        return currentIndex < list.size();
    }

    @Override
    public List<T> next() {
        List<T> tList = new ArrayList<>();
        int current = 0;
        while (current < batchSize && currentIndex + 1 <= list.size()) {
            tList.add(list.get(currentIndex));
            currentIndex++;
            current++;
        }
        return tList;
    }

    public static void main(String[] args) {
        List<Integer> list1 = List.of(1,2,3,4,5,6,7,8,9,10,11);
        Iterator<List<Integer>> listIterator = new BatchIterator<>(list1, 3);
        while (listIterator.hasNext()) {
            System.out.println(listIterator.next());
        }
    }
}
