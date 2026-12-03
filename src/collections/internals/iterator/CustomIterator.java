package collections.internals.iterator;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class CustomIterator<T> implements Iterator<T> {

    private List<T> list;

    private int currentIndex = 0;

    public CustomIterator(List<T> list) {
        this.list = list;
    }

    @Override
    public boolean hasNext() {
         // For returning alternate elements
         return currentIndex < list.size();
    }

    @Override
    public T next() {
        // For returning alternate elements
        // T t = list.get(currentIndex);
        // currentIndex += 2;

        // For returning only even numbers
        T t = null;
        while (currentIndex < list.size()) {
            if ((Integer) list.get(currentIndex) % 2 == 0) {
                t = list.get(currentIndex);
                currentIndex++;
                break;
            }
            currentIndex++;
        }
        return t;
    }

    public static void main(String[] args) {
        List<Integer> list = List.of(1,2,3,4,5);
        Map<Integer, String> map = Map.of(1, "1", 2, "2", 3, "3", 4, "4", 5, "5");

        Iterator<Integer> iterator = new CustomIterator<>(list);
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

//        Iterator<Integer> integerIterator = new CustomIterator<>(new ArrayList<>(map.keySet()));
//        while (integerIterator.hasNext()) {
//            System.out.println(map.get(integerIterator.next()));
//        }
    }
}

