import java.util.ArrayList;
import java.util.List;

public class Diary {

    private String username;
    private String password;
    private boolean isLocked;
    private List<Entry> entries;

    public Diary(String username, String password) {

        this.username = username;
        this.password = password;
        this.isLocked = true;
        this.entries = new ArrayList<>();
    }

    public void unlockDiary() {
        isLocked = false;
        System.out.println("Diary unlocked successfully.");
    }

    public void lockDiary() {
        isLocked = true;
        System.out.println("Diary locked successfully.");
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void createEntry(String title, String body) {

        if (isLocked) {
            System.out.println("Unlock your diary first.");
            return;
        }

        int id = entries.size() + 1;

        Entry entry = new Entry(id, title, body);

        entries.add(entry);

        System.out.println("Entry created successfully.");
    }

    public void deleteEntry(int id) {

        if (isLocked) {
            System.out.println("Unlock your diary first.");
            return;
        }

        Entry entry = findEntryById(id);

        if (entry != null) {
            entries.remove(entry);
            System.out.println("Entry deleted successfully.");
        } else {
            System.out.println("Entry not found.");
        }
    }

    public Entry findEntryById(int id) {

        if (isLocked) {
            System.out.println("Unlock your diary first.");
            return null;
        }

        for (Entry entry : entries) {

            if (entry.getId() == id) {
                return entry;
            }
        }

        return null;
    }

    public void updateEntry(int id, String title, String body) {

        if (isLocked) {
            System.out.println("Unlock your diary first.");
            return;
        }

        Entry entry = findEntryById(id);

        if (entry != null) {

            entry.setTitle(title);
            entry.setBody(body);

            System.out.println("Entry updated successfully.");

        } else {
            System.out.println("Entry not found.");
        }
    }

    public String getPassword() {
        return password;
    }
}
