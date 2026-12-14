public class ASCIIArt {

    public static void main(String[] args) {

        char[][] picture = new char[8][15];

        for (int row = 0; row < picture.length; row++) {
            for (int column = 0; column < picture[row].length; column++) {
                picture[row][column] = ' ';
            }
        }
        
        picture[0][7] = '*';

        picture[1][6] = '*';
        picture[1][7] = '*';
        picture[1][8] = '*';

        picture[2][5] = '*';
        picture[2][6] = '*';
        picture[2][7] = '*';
        picture[2][8] = '*';
        picture[2][9] = '*';

        picture[3][4] = '*';
        picture[3][5] = '*';
        picture[3][6] = '*';
        picture[3][7] = '*';
        picture[3][8] = '*';
        picture[3][9] = '*';
        picture[3][10] = '*';

        picture[4][3] = '*';
        picture[4][4] = '*';
        picture[4][5] = '*';
        picture[4][6] = '*';
        picture[4][7] = '*';
        picture[4][8] = '*';
        picture[4][9] = '*';
        picture[4][10] = '*';
        picture[4][11] = '*';

        picture[5][6] = '|';
        picture[5][8] = '|';

        picture[6][6] = '|';
        picture[6][8] = '|';

        picture[7][5] = '-';
        picture[7][6] = '-';
        picture[7][7] = '-';
        picture[7][8] = '-';
        picture[7][9] = '-';

        for (int row = 0; row < picture.length; row++) {
            for (int column = 0; column < picture[row].length; column++) {
                System.out.print(picture[row][column]);
            }

            System.out.println();
        }
    }
}
