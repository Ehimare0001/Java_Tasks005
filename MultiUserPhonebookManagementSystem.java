import java.util.Scanner;

public class MultiUserPhonebookManagementSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] usernames = {"ada", "chidi"};
        String[] passwords = {"ada123", "chidi123"};

        String[][] names = {
            {"Mama", "David"},
            {"Dad", "Tunde"}
        };

        String[][] phones = {
            {"08011112222", "08033334444"},
            {"08055556666", "08077778888"}
        };

        boolean running = true;

        while (running) {

            System.out.println("===== PHONEBOOK SYSTEM =====");

            System.out.print("Username: ");
            String username = input.nextLine();

            System.out.print("Password: ");
            String password = input.nextLine();

            int user = -1;

            for (int i = 0; i < usernames.length; i++) {

                if (username.equals(usernames[i]) &&
                    password.equals(passwords[i])) {

                    user = i;
                    break;
                }
            }

            if (user == -1) {

                System.out.println("Invalid username or password.");
                break;

            } else {

                System.out.println("Login successful!");

                boolean loggedIn = true;

                while (loggedIn) {

                    System.out.println("===== MY PHONEBOOK =====");
                    System.out.println("1. View Contacts");
                    System.out.println("2. View Contact Details");
                    System.out.println("3. Logout");
                    System.out.println("0. Exit Application");

                    System.out.print("Choose an option: ");
                    int choice = input.nextInt();

                    switch (choice) {

                        case 1:

                            System.out.println("===== MY CONTACTS =====");

                            for (int i = 0; i < names[user].length; i++) {

                                System.out.println((i + 1) + ". " + names[user][i]);
                            }

                            break;

                        case 2:

                            System.out.println("===== MY CONTACTS =====");

                            for (int i = 0; i < names[user].length; i++) {

                                System.out.println((i + 1) + ". " + names[user][i]);
                            }

                            System.out.print("Enter contact position: ");
                            int position = input.nextInt();

                            if (position >= 1 && position <= names[user].length) {

                                System.out.println("===== CONTACT DETAILS =====");
                                System.out.println("Name: " + names[user][position - 1]);
                                System.out.println("Phone: " + phones[user][position - 1]);

                            } else {

                                System.out.println("Invalid contact position.");
                            }

                            break;

                        case 3:

                            System.out.println("Logged out successfully.");
                            loggedIn = false;
                            break;

                        case 0:

                            System.out.println("Thank you for using Phonebook System.");
                            loggedIn = false;
                            running = false;
                            break;

                        default:

                            System.out.println("Invalid option.");
                    }
                }

                input.nextLine();
            }
        }
    }
}
