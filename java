import java.util.Scanner;

public class TextBasedPlatformGame {

    static String[] map = {
            "####################",
            "#P_____#__#__G____#",
            "#______#__#__#####",
            "#______#__#_______#",
            "####################"
    };

    static int playerRow = 1;
    static int playerCol = 1;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMap();

            System.out.println("Hareket (a=sol, d=sağ, w=zıpla, q=çık): ");
            char move = scanner.next().charAt(0);

            if (move == 'q') {
                System.out.println("Oyun bitti!");
                break;
            }

            movePlayer(move);

            if (map[playerRow].charAt(playerCol) == 'G') {
                printMap();
                System.out.println("🎉 Tebrikler! Hedefe ulaştın.");
                break;
            }
        }

        scanner.close();
    }

    static void movePlayer(char move) {

        int newRow = playerRow;
        int newCol = playerCol;

        if (move == 'a') newCol--;
        if (move == 'd') newCol++;
        if (move == 'w') newRow--; // zıplama

        if (isValidMove(newRow, newCol)) {
            updatePosition(newRow, newCol);
        }
    }

    static boolean isValidMove(int row, int col) {
        char target = map[row].charAt(col);
        return target != '#';
    }

    static void updatePosition(int newRow, int newCol) {

        map[playerRow] = map[playerRow].substring(0, playerCol)
                + '_'
                + map[playerRow].substring(playerCol + 1);

        playerRow = newRow;
        playerCol = newCol;

        map[playerRow] = map[playerRow].substring(0, playerCol)
                + 'P'
                + map[playerRow].substring(playerCol + 1);
    }

    static void printMap() {
        for (String row : map) {
            System.out.println(row);
        }
        System.out.println();
    }
}
