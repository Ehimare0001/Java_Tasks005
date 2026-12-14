public class MyStack {

    private String[] elements;
    private int numberOfElements;

    MyStack(int capacity) {
        elements = new String[capacity];
        numberOfElements = 0;
    }

    public void push(String item) {

        if (numberOfElements == elements.length) {
            throw new IllegalStateException("Stack is full");
        }

        elements[numberOfElements] = item;
        numberOfElements++;
    }

    void pop() {

        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }

        numberOfElements--;
        elements[numberOfElements] = null;
    }

    boolean isEmpty() {

        return numberOfElements == 0;
    }

    String peek() {

        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }

        return elements[numberOfElements - 1];
    }

    public int numberOfElements() {

        return numberOfElements;
    }
}
