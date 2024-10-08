package ic.doc;

import java.util.LinkedList;

public class RecentlyUsedList<T> {

    private LinkedList<T> items;

    public RecentlyUsedList() {
        this.items = new LinkedList<>();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void add(T item) {
        items.remove(item); // Remove if it already exists (to ensure uniqueness)
        items.addFirst(item); // Add the new item at the front
    }

    public int size() {
        return items.size();
    }

    public T get(int index) {
        if (index < 0 || index >= items.size()) {
            throw new IndexOutOfBoundsException("Invalid index");
        }
        return items.get(index);
    }

}
