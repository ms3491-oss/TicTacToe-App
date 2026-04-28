package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Random;
import java.util.Scanner;

public class Main {

    static final int SIZE = 3;
    static final char EMPTY = '-';

    public static void main(String[] args) {

        char[][] board = createBoard();
        printBoard(board);

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // UC2: Toss
        boolean userTurn = random.nextBoolean();

        char userSymbol = userTurn ? 'X' : 'O';
        char computerSymbol = (userSymbol == 'X') ? 'O' : 'X';

        System.out.println(userTurn ? "User starts" : "Computer starts");
        System.out.println("User: " + userSymbol + " | Computer: " + computerSymbol);

        // UC8: Game Loop
        while (true) {

            char currentSymbol = userTurn ? userSymbol : computerSymbol;

            if (userTurn) {
                userMove(board, scanner, userSymbol);
            } else {
                computerMove(board, computerSymbol, random);
            }

            printBoard(board);

            // UC9: Check Win
            if (checkWin(board, currentSymbol)) {
                System.out.println(userTurn ? "User Wins!" : "Computer Wins!");
                break;
            }

            // UC10: Check Draw
            if (isDraw(board)) {
                System.out.println("It's a Draw!");
                break;
            }

            // Switch turn
            userTurn = !userTurn;
        }

        scanner.close();
    }

    // UC1: Create Board
    static char[][] createBoard() {
        char[][] board = new char[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = EMPTY;
            }
        }
        return board;
    }

    // UC1: Print Board
    static void printBoard(char[][] board) {
        System.out.println();
        for (char[] row : board) {
            for (char cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }

    // UC3,4,5,6: User Move
    static void userMove(char[][] board, Scanner scanner, char symbol) {
        while (true) {
            System.out.print("Enter slot (1-9): ");
            int slot = scanner.nextInt();

            int row = (slot - 1) / SIZE;
            int col = (slot - 1) % SIZE;

            if (isValidMove(board, row, col)) {
                placeMove(board, row, col, symbol);
                break;
            } else {
                System.out.println("Invalid move! Try again.");
            }
        }
    }

    // UC7: Computer Move (Random)
    static void computerMove(char[][] board, char symbol, Random random) {
        while (true) {
            int slot = random.nextInt(9) + 1;

            int row = (slot - 1) / SIZE;
            int col = (slot - 1) % SIZE;

            if (isValidMove(board, row, col)) {
                placeMove(board, row, col, symbol);
                System.out.println("Computer chose slot: " + slot);
                break;
            }
        }
    }

    // UC5: Validate Move
    static boolean isValidMove(char[][] board, int row, int col) {
        return row >= 0 && row < SIZE &&
                col >= 0 && col < SIZE &&
                board[row][col] == EMPTY;
    }

    // UC6: Place Move
    static void placeMove(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // UC9: Check Win
    static boolean checkWin(char[][] board, char symbol) {

        // Rows & Columns
        for (int i = 0; i < SIZE; i++) {
            if ((board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) ||
                    (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol)) {
                return true;
            }
        }

        // Diagonals
        return (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) ||
                (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol);
    }

    // UC10: Check Draw
    static boolean isDraw(char[][] board) {
        for (char[] row : board) {
            for (char cell : row) {
                if (cell == EMPTY) return false;
            }
        }
        return true;
    }
}