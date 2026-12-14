import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MyLinkedListTest {

    private MyLinkedList list;

    @BeforeEach
    void setup() {
        list = new MyLinkedList();
    }

    @Test
    void testThatLinkedListIsEmptyWhenItIsFirstCreated() {
        assertTrue(list.isEmpty());
    }

    @Test
    void testThatLinkedListCanAddDifferentPeopleSuccessfully() {
        list.add("Daniel");
        list.add("Esther");
        list.add("Michael");

        assertEquals(3, list.size());
    }

    @Test
    void testThatLinkedListCanReturnAPersonAtASpecificIndex() {
        list.add("Daniel");
        list.add("Esther");
        list.add("Michael");

        assertEquals("Esther", list.get(1));
    }

    @Test
    void testThatLinkedListCanAddAPersonAtTheBeginning() {
        list.add("Daniel");
        list.add("Esther");

        list.addFirst("Michael");

        assertEquals("Michael", list.get(0));
    }

    @Test
    void testThatLinkedListCanRemoveAPersonSuccessfully() {
        list.add("Daniel");
        list.add("Esther");
        list.add("Michael");

        list.remove("Esther");

        assertEquals(2, list.size());
        assertFalse(list.contains("Esther"));
    }
}
