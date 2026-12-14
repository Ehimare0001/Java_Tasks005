import java.util.Scanner;

public class ContactManagementSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] names = {"Ada Okafor", "Chidi Eze", "Amaka Bello"};

        String[] phoneNumbers = {"08031234567", "08059876543", "08123456789"};

        String[] emails = {"ada@example.com", "chidi@example.com", "amaka@example.com"};

        System.out.println("====================================");
        System.out.println("       CONTACT MANAGEMENT");
        System.out.println("====================================");

        System.out.println("CONTACT LIST");

        for (int count = 0; count < names.length; count++) {

            System.out.println((count + 1) + ". " + names[count]);

        }

        System.out.print("Enter contact number to view: ");
        int choice = input.nextInt();

        if (choice >= 1 && choice <= names.length) {

            System.out.println("------------------------------------");
            System.out.println("          CONTACT DETAILS");
            System.out.println("------------------------------------");

            System.out.println("Name: " + names[choice - 1]);

            System.out.println("Phone: " + phoneNumbers[choice - 1]);

            System.out.println("Email: " + emails[choice - 1]);

            System.out.println("------------------------------------");

        } else {

            System.out.println("Invalid contact number!");

        }

    }
}
