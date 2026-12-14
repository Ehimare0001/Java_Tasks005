import java.util.Map;
import java.util.HashMap;

public class MyMap {

    private Map<String, String> contacts;

    public MyMap() {
        contacts = new HashMap<>();
    }

    public void add(String name, String phoneNumber) {
        contacts.put(name, phoneNumber);
    }

    public String get(String name) {
        return contacts.get(name);
    }

    public void remove(String name) {
        contacts.remove(name);
    }

    public boolean contains(String name) {
        return contacts.containsKey(name);
    }

    public int size() {
        return contacts.size();
    }

    public boolean isEmpty() {
        return contacts.isEmpty();
    }
}
