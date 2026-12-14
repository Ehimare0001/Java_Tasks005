import java.util.ArrayList;
import java.util.List;

public class Diaries {

    private List<Diary> diaries;

    public Diaries() {
        diaries = new ArrayList<>();
    }

    public void add(String username, String password) {

        Diary diary = new Diary(username, password);

        diaries.add(diary);

        System.out.println("Diary created successfully.");
    }

    public Diary findByUsername(String username) {

        for (Diary diary : diaries) {

            if (diary.getUsername().equals(username)) {
                return diary;
            }
        }

        return null;
    }

    public void delete(String username, String password) {

        Diary diary = findByUsername(username);

        if (diary != null && diary.getPassword().equals(password)) {

            diaries.remove(diary);

            System.out.println("Diary deleted successfully.");

        } else {
            System.out.println("Diary not found or incorrect password.");
        }
    }
}
