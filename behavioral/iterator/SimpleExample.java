package behavioral.iterator;

import java.util.ArrayList;
import java.util.List;

public class SimpleExample {
    public static void main(String[] args) {
        NameCollection names = new NameCollection();
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");

        MyIterator<String> iterator = names.createIterator();

        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }
    }
}

// Iterator interface
interface MyIterator<T> {
    boolean hasNext();
    T next();
}

// Collection interface
interface MyCollection<T> {
    MyIterator<T> createIterator();
}

// Concrete collection
class NameCollection implements MyCollection<String> {
    private List<String> names = new ArrayList<>();

    public void add(String name) {
        names.add(name);
    }

    @Override
    public MyIterator<String> createIterator() {
        return new NameIterator();
    }

    private class NameIterator implements MyIterator<String> {
        private int index = 0;

        @Override
        public boolean hasNext() {
            return index < names.size();
        }

        @Override
        public String next() {
            return names.get(index++);
        }
    }
}
