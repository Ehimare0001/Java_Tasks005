import java.util.Scanner;

public class MultiDestinationAirlineReservationSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] flightNumbers = {"SC101", "SC202", "SC303"};

        String[] destinations = {"Abuja", "Port Harcourt", "Enugu"};

        char[][][] seats = new char[3][][];

        seats[0] = new char[4][4];
        seats[1] = new char[5][4];
        seats[2] = new char[6][4];

        for (int flight = 0; flight < seats.length; flight++) {

            for (int row = 0; row < seats[flight].length; row++) {

                for (int seat = 0; seat < seats[flight][row].length; seat++) {

                    seats[flight][row][seat] = 'O';
                }
            }
        }

        System.out.println("===============================");
        System.out.println(" AIRLINE RESERVATION SYSTEM");
        System.out.println("===============================");

        System.out.println("Flights from Lagos");

        for (int flight = 0; flight < destinations.length; flight++) {

            System.out.println((flight + 1) + ". " + destinations[flight]
                    + " - " + flightNumbers[flight]);
        }

        System.out.print("Choose your destination: ");
        int choice = input.nextInt();

        if (choice >= 1 && choice <= destinations.length) {

            int selectedFlight = choice - 1;

            System.out.println("Flight: " + flightNumbers[selectedFlight]);
            System.out.println("Destination: " + destinations[selectedFlight]);

            System.out.println(" 1  2  3  4");

            for (int row = 0; row < seats[selectedFlight].length; row++) {

                System.out.print("Row " + (row + 1) + " ");

                for (int seat = 0; seat < seats[selectedFlight][row].length; seat++) {

                    System.out.print(" " + seats[selectedFlight][row][seat] + " ");
                }

                System.out.println();
            }

            System.out.print("Enter row number: ");
            int rowNumber = input.nextInt();

            System.out.print("Enter seat number: ");
            int seatNumber = input.nextInt();

            if (rowNumber >= 1 && rowNumber <= seats[selectedFlight].length
                    && seatNumber >= 1 && seatNumber <= 4) {

                seats[selectedFlight][rowNumber - 1][seatNumber - 1] = 'X';

                System.out.println("Seat reserved successfully!");

                System.out.println("Updated Seating Arrangement:");

                System.out.println(" 1  2  3  4");

                for (int row = 0; row < seats[selectedFlight].length; row++) {

                    System.out.print("Row " + (row + 1) + " ");

                    for (int seat = 0; seat < seats[selectedFlight][row].length; seat++) {

                        System.out.print(" " + seats[selectedFlight][row][seat] + " ");
                    }

                    System.out.println();
                }

            } else {

                System.out.println("Invalid row or seat number.");
            }

        } else {

            System.out.println("Invalid destination choice.");
        }

    }
}

