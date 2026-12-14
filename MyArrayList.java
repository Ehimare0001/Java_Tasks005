import java.util.ArrayList;

public class MyArrayList {

    private ArrayList<String> people;

    public MyArrayList() {
        people = new ArrayList<>();
    }

    public void add(String person) {
        people.add(person);
    }

    public void remove(String person) {
        people.remove(person);
    }

    public String get(int index) {
        return people.get(index);
    }

    public int size() {
        return people.size();
    }

    public boolean isEmpty() {
        return people.isEmpty();
    }
}

