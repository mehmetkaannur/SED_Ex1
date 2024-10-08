package ic.doc;

import org.junit.Test;

import static junit.framework.TestCase.*;

public class RecentlyUsedListTest {
    @Test
    public void listEmptyWhenInitializedTest() {
        RecentlyUsedList<String> list = new RecentlyUsedList<>();
        assertTrue(list.isEmpty());
    }

    @Test
    public void addItemToListTest() {
        RecentlyUsedList<String> list = new RecentlyUsedList<>();
        list.add("Item1");
        assertFalse(list.isEmpty());
        assertEquals(1, list.size());
    }

    @Test
    public void lifoQueueTest() {
        RecentlyUsedList<String> list = new RecentlyUsedList<>();
        list.add("Item1");
        list.add("Item2");
        assertEquals("Item2", list.get(0));
        assertEquals("Item1", list.get(1));
    }
}
