import java.util.Scanner;

public class AirlineReservation {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        char[][] seats = new char[6][4];

        for (int row = 0; row < 6; row++) {
            for (int column = 0; column < 4; column++) {
                seats[row][column] = 'O';
            }
        }

        System.out.println("Welcome to the Airline Reservation System");

        System.out.println(" A  B  C  D");

        for (int row = 0; row < 6; row++) {
            System.out.print("Row " + (row + 1) + "  ");

            for (int column = 0; column < 4; column++) {
                System.out.print(seats[row][column] + "  ");
            }

            System.out.println();
        }

        System.out.print("Enter row number: ");
        int rowNumber = input.nextInt();

        System.out.print("Enter seat letter: ");
        char seatLetter = input.next().toUpperCase().charAt(0);

        int rowIndex = rowNumber - 1;
        int columnIndex = seatLetter - 'A';

        seats[rowIndex][columnIndex] = 'X';

        System.out.println("Seat " + rowNumber + seatLetter + " has been reserved.");

        System.out.println("Updated Seating Arrangement:");

        System.out.println(" A  B  C  D");

        for (int row = 0; row < 6; row++) {
            System.out.print("Row " + (row + 1) + "  ");

            for (int column = 0; column < 4; column++) {
                System.out.print(seats[row][column] + "  ");
            }

            System.out.println();
        }

    }
}
