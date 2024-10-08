package ic.doc;

import org.junit.Test;

import static junit.framework.TestCase.assertEquals;
import static junit.framework.TestCase.assertTrue;
import static junit.framework.TestCase.assertFalse;
import static junit.framework.TestCase.fail;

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

  @Test
  public void duplicateMovesItemToTest() {
    RecentlyUsedList<String> list = new RecentlyUsedList<>();
    list.add("Item1");
    list.add("Item2");
    list.add("Item1"); // Re-adding "Item1" should move it to the front
    assertEquals("Item1", list.get(0));
    assertEquals("Item2", list.get(1));
  }

  @Test
  public void retrieveItemsInCorrectOrderTest() {
    RecentlyUsedList<String> list = new RecentlyUsedList<>();
    list.add("Item1");
    list.add("Item2");
    list.add("Item3");
    assertEquals("Item3", list.get(0));
    assertEquals("Item2", list.get(1));
    assertEquals("Item1", list.get(2));
  }

  @Test
  public void throwsInvalidIndexExceptionTest() {
    RecentlyUsedList<String> list = new RecentlyUsedList<>();
    list.add("Item1");

    try {
      list.get(5); // Trying to access an invalid index
      fail("Expected an IndexOutOfBoundsException to be thrown");
    } catch (IndexOutOfBoundsException e) {
      assertEquals("Invalid index", e.getMessage());
    }
  }
}
