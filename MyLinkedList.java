import java.util.LinkedList;

public class MyLinkedList {

    private LinkedList<String> people;

    public MyLinkedList() {
        people = new LinkedList<>();
    }

    public void add(String person) {
        people.add(person);
    }

    public void addFirst(String person) {
        people.addFirst(person);
    }

    public void addLast(String person) {
        people.addLast(person);
    }

    public String get(int index) {
        return people.get(index);
    }

    public void remove(String person) {
        people.remove(person);
    }

    public boolean contains(String person) {
        return people.contains(person);
    }

    public int size() {
        return people.size();
    }

    public boolean isEmpty() {
        return people.isEmpty();
    }
}
