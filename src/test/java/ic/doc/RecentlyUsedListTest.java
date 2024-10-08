package ic.doc;

import org.junit.Test;

import static junit.framework.TestCase.assertTrue;

public class RecentlyUsedListTest {
    @Test
    public void listEmptyWhenInitialized() {
        RecentlyUsedList<String> list = new RecentlyUsedList<>();
        assertTrue(list.isEmpty());
    }
}
