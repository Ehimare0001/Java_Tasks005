import java.util.Scanner;

public class TicTacToe {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[][] board = {
                {"1", "2", "3"},
                {"4", "5", "6"},
                {"7", "8", "9"}
        };

        displayBoard(board);

        for (int move = 0; move < 9; move++) {

            String player;

            if (move % 2 == 0) {
                player = "X";
            } else {
                player = "O";
            }

            System.out.print("Player " + player + ", select a position (1-9): ");
            int position = input.nextInt();

            
            int row = (position - 1) / 3;
            int column = (position - 1) % 3;

            board[row][column] = player;

            displayBoard(board);
        }

        System.out.println("Game Over!");

    }

    public static void displayBoard(String[][] board) {

        for (int row = 0; row < 3; row++) {

            for (int column = 0; column < 3; column++) {

                System.out.print(board[row][column]);

                if (column < 2) {
                    System.out.print(" | ");
                }
            }

            System.out.println();

            if (row < 2) {
                System.out.println("---+---+---");
            }
        }
    }
}
            
         
