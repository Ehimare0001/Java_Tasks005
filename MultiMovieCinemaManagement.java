import java.util.Scanner;

public class MultiMovieCinemaManagement {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] movies = {
            "The Lion Adventure",
            "Space Explorers",
            "Mystery at Midnight"
        };

        char[][][] seats = new char[3][][];

        seats[0] = new char[4][5];
        seats[1] = new char[5][6];
        seats[2] = new char[6][4];

        for (int movie = 0; movie < 3; movie++) {

            for (int row = 0; row < seats[movie].length; row++) {

                for (int seat = 0; seat < seats[movie][row].length; seat++) {

                    seats[movie][row][seat] = 'O';

                }
            }
        }

        System.out.println("==============================");
        System.out.println(" MULTI-MOVIE CINEMA MANAGEMENT");
        System.out.println("==============================");

        System.out.println("Available Movies");

        for (int movie = 0; movie < 3; movie++) {

            System.out.println((movie + 1) + ". " + movies[movie]);

        }

        System.out.print("Choose a movie: ");
        int choice = input.nextInt();

        if (choice < 1 || choice > 3) {

            System.out.println("Invalid movie selection!");

        } else {

            int movieIndex = choice - 1;

            System.out.println("Movie: " + movies[movieIndex]);

            System.out.print("     ");

            for (int seat = 0; seat < seats[movieIndex][0].length; seat++) {

                System.out.print((seat + 1) + " ");

            }

            System.out.println();

            for (int row = 0; row < seats[movieIndex].length; row++) {

                System.out.print("Row " + (row + 1) + "  ");

                for (int seat = 0; seat < seats[movieIndex][row].length; seat++) {

                    System.out.print(seats[movieIndex][row][seat] + " ");

                }

                System.out.println();

            }

            System.out.print("Enter row number: ");
            int rowNumber = input.nextInt();

            System.out.print("Enter seat number: ");
            int seatNumber = input.nextInt();

            if (rowNumber < 1 || rowNumber > seats[movieIndex].length ||
                seatNumber < 1 || seatNumber > seats[movieIndex][rowNumber - 1].length) {

                System.out.println("Invalid seat selection!");

            } else {

                if (seats[movieIndex][rowNumber - 1][seatNumber - 1] == 'O') {

                    seats[movieIndex][rowNumber - 1][seatNumber - 1] = 'X';

                    System.out.println("Seat reserved successfully!");

                } else {

                    System.out.println("Sorry, this seat is already reserved!");

                }

                System.out.println("Updated Seating Arrangement:");

                System.out.println("Movie: " + movies[movieIndex]);

                System.out.print("     ");

                for (int seat = 0; seat < seats[movieIndex][0].length; seat++) {

                    System.out.print((seat + 1) + " ");

                }

                System.out.println();

                for (int row = 0; row < seats[movieIndex].length; row++) {

                    System.out.print("Row " + (row + 1) + "  ");

                    for (int seat = 0; seat < seats[movieIndex][row].length; seat++) {

                        System.out.print(seats[movieIndex][row][seat] + " ");

                    }

                    System.out.println();

                }

            }

        }

    }
}
