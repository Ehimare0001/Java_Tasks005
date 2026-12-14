import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MyArrayListTest {

    private MyArrayList list;

    @BeforeEach
    public void setup() {
        list = new MyArrayList();
    }

    @Test
    public void testListIsEmpty() {
        assertTrue(list.isEmpty());
    }

    @Test
    public void testAddingPeople() {
        list.add("Daniel");
        list.add("Esther");
        list.add("Michael");
        list.add("Grace");
        list.add("Samuel");

        assertEquals(5, list.size());
    }

    @Test
    public void testGettingPerson() {
        list.add("Daniel");
        list.add("Esther");
        list.add("Michael");
        list.add("Grace");
        list.add("Samuel");

        assertEquals("Michael", list.get(2));
    }

    @Test
    public void testRemovingPerson() {
        list.add("Daniel");
        list.add("Esther");
        list.add("Michael");
        list.add("Grace");
        list.add("Samuel");

        list.remove("Michael");

        assertEquals(4, list.size());
        assertEquals("Grace", list.get(2));
    }

    @Test
    public void testListIsNotEmpty() {
        list.add("Daniel");

        assertFalse(list.isEmpty());
    }
}

