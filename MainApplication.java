import java.util.Scanner;

public class MainApplication {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Diaries diaries = new Diaries();

        while (true) {

            System.out.println("===== DIARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Diary");
            System.out.println("2. Open Diary");
            System.out.println("3. Delete Diary");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            String choice = input.nextLine();

            if (choice.equals("1")) {

                System.out.print("Enter username: ");
                String username = input.nextLine();

                System.out.print("Enter password: ");
                String password = input.nextLine();

                diaries.add(username, password);

            } else if (choice.equals("2")) {

                System.out.print("Enter username: ");
                String username = input.nextLine();

                Diary diary = diaries.findByUsername(username);

                if (diary != null) {

                    diary.unlockDiary();

                    while (true) {

                        System.out.println("===== DIARY MENU =====");
                        System.out.println("1. Add Entry");
                        System.out.println("2. Find Entry");
                        System.out.println("3. Update Entry");
                        System.out.println("4. Delete Entry");
                        System.out.println("5. Lock Diary");

                        System.out.print("Enter your choice: ");
                        String diaryChoice = input.nextLine();

                        if (diaryChoice.equals("1")) {

                            System.out.print("Enter title: ");
                            String title = input.nextLine();

                            System.out.print("Enter body: ");
                            String body = input.nextLine();

                            diary.createEntry(title, body);

                        } else if (diaryChoice.equals("2")) {

                            System.out.print("Enter entry ID: ");
                            int id = Integer.parseInt(input.nextLine());

                            Entry entry = diary.findEntryById(id);

                            if (entry != null) {

                                System.out.println("Title: " + entry.getTitle());
                                System.out.println("Body: " + entry.getBody());
                                System.out.println("Date: " + entry.getDateCreated());

                            } else {
                                System.out.println("Entry not found.");
                            }

                        } else if (diaryChoice.equals("3")) {

                            System.out.print("Enter entry ID: ");
                            int id = Integer.parseInt(input.nextLine());

                            System.out.print("Enter new title: ");
                            String title = input.nextLine();

                            System.out.print("Enter new body: ");
                            String body = input.nextLine();

                            diary.updateEntry(id, title, body);

                        } else if (diaryChoice.equals("4")) {

                            System.out.print("Enter entry ID: ");
                            int id = Integer.parseInt(input.nextLine());

                            diary.deleteEntry(id);

                        } else if (diaryChoice.equals("5")) {

                            diary.lockDiary();
                            break;

                        } else {

                            System.out.println("Invalid choice.");
                        }
                    }

                } else {
                    System.out.println("Diary not found.");
                }

            } else if (choice.equals("3")) {

                System.out.print("Enter username: ");
                String username = input.nextLine();

                System.out.print("Enter password: ");
                String password = input.nextLine();

                diaries.delete(username, password);

            } else if (choice.equals("4")) {

                System.out.println("Thank you for using the Diary Management System.");
                break;

            } else {

                System.out.println("Invalid choice.");
            }
        }
    }
}
