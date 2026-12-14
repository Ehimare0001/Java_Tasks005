import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MyStackTest {

    private MyStack stack;

    @BeforeEach
    void setup() {
        stack = new MyStack(5);
    }

    @Test
    void testThatNewStackHasZeroElements() {
        assertTrue(stack.isEmpty());
    }

    @Test
    void testThatAddingElementsIncreasesNumberOfElements() {

        assertTrue(stack.isEmpty());

        stack.push("Rice");
        stack.push("Beans");
        stack.push("Yam");

        assertEquals(3, stack.numberOfElements());
    }

    @Test
    void testThatPoppingAnElementDecreasesTheNumberOfElements() {

        assertTrue(stack.isEmpty());

        stack.push("Red");
        stack.push("Blue");
        stack.push("Green");
        stack.push("Yellow");
        stack.push("Black");

        assertEquals(5, stack.numberOfElements());

        stack.pop();
        stack.pop();
        stack.pop();

        assertEquals(2, stack.numberOfElements());
    }

    @Test
    void testThatTopElementCanBeAccessed() {

        assertTrue(stack.isEmpty());

        stack.push("Monday");
        stack.push("Tuesday");
        stack.push("Wednesday");
        stack.push("Thursday");

        assertEquals(4, stack.numberOfElements());

        assertEquals("Thursday", stack.peek());
    }
}

