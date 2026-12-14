import java.util.Scanner;

public class CinemaSeatingChart {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        char[][] seats = new char[4][5];

        for (int row = 0; row < 4; row++) {
            for (int column = 0; column < 5; column++) {
                seats[row][column] = 'O';
            }
        }

        System.out.println("Cinema Seating Chart");

        for (int row = 0; row < 4; row++) {
            for (int column = 0; column < 5; column++) {
                System.out.print(seats[row][column] + " ");
            }
            System.out.println();
        }

        System.out.print("Enter row number: ");
        int row = input.nextInt();

        System.out.print("Enter seat number: ");
        int seat = input.nextInt();

        row = row - 1;
        seat = seat - 1;

        seats[row][seat] = 'X';

        System.out.println("Updated Seating Chart:");

        for (int rowIndex = 0; rowIndex < 4; rowIndex++) {
            for (int column = 0; column < 5; column++) {
                System.out.print(seats[rowIndex][column] + " ");
            }
            System.out.println();
        }

    }
}
