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

}
