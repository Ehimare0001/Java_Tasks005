import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MyMapTest {

    private MyMap map;

    @BeforeEach
    void setup() {
        map = new MyMap();
    }

    @Test
    void testThatMapStartsEmptyWhenItIsFirstCreated() {
        assertTrue(map.isEmpty());
    }

    @Test
    void testThatMapCanAddDifferentContactsSuccessfully() {
        map.add("Daniel", "08012345678");
        map.add("Esther", "08023456789");
        map.add("Michael", "08034567890");

        assertEquals(3, map.size());
    }

    @Test
    void testThatMapCanReturnThePhoneNumberForAContact() {
        map.add("Daniel", "08012345678");

        assertEquals("08012345678", map.get("Daniel"));
    }

    @Test
    void testThatMapCanRemoveAContactSuccessfully() {
        map.add("Daniel", "08012345678");
        map.add("Esther", "08023456789");

        map.remove("Daniel");

        assertEquals(1, map.size());
        assertFalse(map.contains("Daniel"));
    }

    @Test
    void testThatMapCanUpdateAnExistingContactsPhoneNumber() {
        map.add("Daniel", "08012345678");

        map.add("Daniel", "08099999999");

        assertEquals("08099999999", map.get("Daniel"));
        assertEquals(1, map.size());
    }
}
