import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    // UC1: Board
    static char[][] board = new char[3][3];

    // UC2: Game state
    static boolean isHumanTurn;
    static char humanSymbol;
    static char computerSymbol;

    public static void main(String[] args) {

        // UC1
        initializeBoard();
        printBoard();

        // UC2
        tossAndAssignSymbols();
        displayTossResult();

        // UC3
        int slot = getUserSlot();
        System.out.println("Slot entered: " + slot);

        // UC4
        int row = getRowFromSlot(slot);
        int col = getColFromSlot(slot);

        System.out.println("Row: " + row);
        System.out.println("Column: " + col);

        // UC5
        boolean valid = isValidMove(row, col);
        System.out.println("Valid move: " + valid);
    }

    // UC1: Initialize board
    static void initializeBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = '-';
            }
        }
    }

    // UC1: Print board
    static void printBoard() {
        System.out.println("\nBoard:");
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                System.out.print(board[row][col] + " ");
            }
            System.out.println();
        }
    }

    // UC2: Toss logic
    static void tossAndAssignSymbols() {
        Random rand = new Random();
        int toss = rand.nextInt(2);

        if (toss == 0) {
            isHumanTurn = true;
            humanSymbol = 'X';
            computerSymbol = 'O';
        } else {
            isHumanTurn = false;
            humanSymbol = 'O';
            computerSymbol = 'X';
        }
    }

    // UC2: Display toss result
    static void displayTossResult() {
        if (isHumanTurn) {
            System.out.println("\nHuman starts first");
        } else {
            System.out.println("\nComputer starts first");
        }

        System.out.println("Human Symbol: " + humanSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
    }

    // UC3: Get user slot
    static int getUserSlot() {
        Scanner sc = new Scanner(System.in);

        System.out.print("\nEnter slot number (1-9): ");
        int slot = sc.nextInt();

        return slot;
    }

    // UC4: Convert slot → row
    static int getRowFromSlot(int slot) {
        return (slot - 1) / 3;
    }

    // UC4: Convert slot → column
    static int getColFromSlot(int slot) {
        return (slot - 1) % 3;
    }

    // UC5: Validate move
    static boolean isValidMove(int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }
        return board[row][col] == '-';
    }
}