import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    static char[][] board = new char[3][3];

    static boolean isHumanTurn;
    static char humanSymbol;
    static char computerSymbol;

    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();

    public static void main(String[] args) {

        initializeBoard();
        tossAndAssignSymbols();

        while (true) {

            printBoard();

            if (isHumanTurn) {
                System.out.println("\nYour turn");
                int slot = getUserSlot();
                int row = getRowFromSlot(slot);
                int col = getColFromSlot(slot);

                if (isValidMove(row, col)) {
                    board[row][col] = humanSymbol;
                    isHumanTurn = false;
                } else {
                    System.out.println("Invalid move, try again.");
                }

            } else {
                System.out.println("\nComputer's turn");

                int row, col;
                do {
                    int slot = rand.nextInt(9) + 1;
                    row = getRowFromSlot(slot);
                    col = getColFromSlot(slot);
                } while (!isValidMove(row, col));

                board[row][col] = computerSymbol;
                isHumanTurn = true;
            }

            // Check win
            if (checkWin(humanSymbol)) {
                printBoard();
                System.out.println("\nYou win!");
                break;
            }

            if (checkWin(computerSymbol)) {
                printBoard();
                System.out.println("\nComputer wins!");
                break;
            }

            // Check draw
            if (isBoardFull()) {
                printBoard();
                System.out.println("\nIt's a draw!");
                break;
            }
        }
    }

    // UC1
    static void initializeBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = '-';
    }

    static void printBoard() {
        System.out.println("\nBoard:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // UC2
    static void tossAndAssignSymbols() {
        if (rand.nextInt(2) == 0) {
            isHumanTurn = true;
            humanSymbol = 'X';
            computerSymbol = 'O';
            System.out.println("You start first (X)");
        } else {
            isHumanTurn = false;
            humanSymbol = 'O';
            computerSymbol = 'X';
            System.out.println("Computer starts first (X)");
        }
    }

    // UC3
    static int getUserSlot() {
        System.out.print("Enter slot (1-9): ");
        return sc.nextInt();
    }

    // UC4
    static int getRowFromSlot(int slot) {
        return (slot - 1) / 3;
    }

    static int getColFromSlot(int slot) {
        return (slot - 1) % 3;
    }

    // UC5
    static boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 &&
               col >= 0 && col < 3 &&
               board[row][col] == '-';
    }

    // Win check
    static boolean checkWin(char symbol) {

        for (int i = 0; i < 3; i++) {
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol)
                return true;

            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol)
                return true;
        }

        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol)
            return true;

        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol)
            return true;

        return false;
    }

    // Draw check
    static boolean isBoardFull() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == '-')
                    return false;
        return true;
    }
}