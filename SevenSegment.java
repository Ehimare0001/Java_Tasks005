import java.util.Scanner;

public class SevenSegment {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        for (int count = 1; count <= 2; count++) {

            System.out.print("Enter 8-bit binary: ");
            String binary = input.nextLine();

            char[][] display = new char[5][4];

      
            for (int row = 0; row < 5; row++) {
                for (int column = 0; column < 4; column++) {
                    display[row][column] = ' ';
                }
            }

          
            if (binary.charAt(7) == '1')
                for (int column = 0; column < 4; column++)
                    display[0][column] = '#';

            if (binary.charAt(2) == '1')
                display[1][0] = '#';

            if (binary.charAt(6) == '1')
                display[1][3] = '#';

            if (binary.charAt(1) == '1')
                for (int column = 0; column < 4; column++)
                    display[2][column] = '#';

            if (binary.charAt(3) == '1')
                display[3][0] = '#';

            if (binary.charAt(5) == '1')
                display[3][3] = '#';

            if (binary.charAt(4) == '1')
                for (int column = 0; column < 4; column++)
                    display[4][column] = '#';

            
            for (int row = 0; row < 5; row++) {
                for (int column = 0; column < 4; column++) {
                    System.out.print(display[row][column]);
                }
                System.out.println();
            }
        }

      
    }
}
