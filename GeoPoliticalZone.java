import java.util.Scanner;

public class GeoPoliticalZone {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a state: ");
        String state = input.nextLine();

        if (state.equalsIgnoreCase("Benue") ||
            state.equalsIgnoreCase("FCT") ||
            state.equalsIgnoreCase("Kogi") ||
            state.equalsIgnoreCase("Kwara") ||
            state.equalsIgnoreCase("Nasarawa") ||
            state.equalsIgnoreCase("Niger") ||
            state.equalsIgnoreCase("Plateau")) {

            System.out.println("North Central");

        } else if (state.equalsIgnoreCase("Adamawa") ||
                   state.equalsIgnoreCase("Bauchi") ||
                   state.equalsIgnoreCase("Borno") ||
                   state.equalsIgnoreCase("Gombe") ||
                   state.equalsIgnoreCase("Taraba") ||
                   state.equalsIgnoreCase("Yobe")) {

            System.out.println("North East");

        } else if (state.equalsIgnoreCase("Kaduna") ||
                   state.equalsIgnoreCase("Katsina") ||
                   state.equalsIgnoreCase("Kano") ||
                   state.equalsIgnoreCase("Kebbi") ||
                   state.equalsIgnoreCase("Sokoto") ||
                   state.equalsIgnoreCase("Jigawa") ||
                   state.equalsIgnoreCase("Zamfara")) {

            System.out.println("North West");

        } else if (state.equalsIgnoreCase("Abia") ||
                   state.equalsIgnoreCase("Anambra") ||
                   state.equalsIgnoreCase("Ebonyi") ||
                   state.equalsIgnoreCase("Enugu") ||
                   state.equalsIgnoreCase("Imo")) {

            System.out.println("South East");

        } else if (state.equalsIgnoreCase("Akwa-Ibom") ||
                   state.equalsIgnoreCase("Bayelsa") ||
                   state.equalsIgnoreCase("Cross-River") ||
                   state.equalsIgnoreCase("Delta") ||
                   state.equalsIgnoreCase("Edo") ||
                   state.equalsIgnoreCase("Rivers")) {

            System.out.println("South South");

        } else if (state.equalsIgnoreCase("Ekiti") ||
                   state.equalsIgnoreCase("Lagos") ||
                   state.equalsIgnoreCase("Osun") ||
                   state.equalsIgnoreCase("Ondo") ||
                   state.equalsIgnoreCase("Ogun") ||
                   state.equalsIgnoreCase("Oyo")) {

            System.out.println("South West");

        } else {

            System.out.println("Invalid state");

        }

    }
}
