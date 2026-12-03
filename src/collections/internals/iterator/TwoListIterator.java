package collections.internals.iterator;

import java.util.Iterator;
import java.util.List;

public class TwoListIterator<T> implements Iterator<T> {

    private List<T> list1;

    private List<T> list2;

    private int fullSize;

    private int firstIndex = 0;
    
    private int secondIndex = 0;
    
    private int currentIndex = 0;

    private boolean pickFirst = true;

    public TwoListIterator(List<T> list1, List<T> list2) {
        this.list1 = list1;
        this.list2 = list2;
        this.fullSize = list1.size() + list2.size();
    }


    @Override
    public boolean hasNext() {
        return currentIndex < fullSize;
    }

    @Override
    public T next() {
        T t;
        if (pickFirst && firstIndex < list1.size()) {
            t = list1.get(firstIndex);
            firstIndex++;
        } else if (!pickFirst && secondIndex < list2.size()){
            t = list2.get(secondIndex);
            secondIndex++;
        } else if (firstIndex >= list1.size()) {
            t = list2.get(secondIndex);
            secondIndex++;
        } else {
            t = list1.get(firstIndex);
            firstIndex++;
        }
        currentIndex++;
        pickFirst = !pickFirst;
        return t;
    }

    public static void main(String[] args) {
        List<Integer> list1 = List.of(1,2,3,4);
        List<Integer> list2 = List.of(5,3,6,7,8,9,5);
        Iterator<Integer> iterator = new TwoListIterator<>(list1, list2);
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
