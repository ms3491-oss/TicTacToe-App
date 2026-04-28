package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        char[][] board = new char[3][3];

        // UC1: Initialize board
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }

        System.out.println("Initial Board:");
        printBoard(board);

        // UC2: Toss
        Random rand = new Random();
        int toss = rand.nextInt(2);

        char userSymbol;
        char computerSymbol;
        boolean userTurn;

        if (toss == 0) {
            userSymbol = 'X';
            computerSymbol = 'O';
            userTurn = true;
            System.out.println("User plays first");
        } else {
            userSymbol = 'O';
            computerSymbol = 'X';
            userTurn = false;
            System.out.println("Computer plays first");
        }

        System.out.println("User Symbol: " + userSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);

        // UC8: Game Loop
        while (true) {

            if (userTurn) {
                System.out.println("\nUser Turn");

                int row, col;

                while (true) {
                    int slot = getUserInput();

                    row = (slot - 1) / 3;
                    col = (slot - 1) % 3;

                    if (isValidMove(board, row, col)) {
                        break;
                    } else {
                        System.out.println("Invalid move! Try again.");
                    }
                }

                placeMove(board, row, col, userSymbol);
                printBoard(board);

                if (checkWin(board, userSymbol)) {
                    System.out.println("User Wins!");
                    break;
                }

            } else {
                System.out.println("\nComputer Turn");

                computerMove(board, computerSymbol);
                printBoard(board);

                if (checkWin(board, computerSymbol)) {
                    System.out.println("Computer Wins!");
                    break;
                }
            }

            // Draw check
            if (isBoardFull(board)) {
                System.out.println("It's a Draw!");
                break;
            }

            // Switch turn
            userTurn = !userTurn;
        }
    }

    // UC3: User Input
    public static int getUserInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter slot (1-9): ");
        return scanner.nextInt();
    }

    // UC5: Validate Move
    public static boolean isValidMove(char[][] board, int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }
        return board[row][col] == '-';
    }

    // UC6: Place Move
    public static void placeMove(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // UC7: Computer Move
    public static void computerMove(char[][] board, char computerSymbol) {
        Random rand = new Random();
        int row, col;

        while (true) {
            int slot = rand.nextInt(9) + 1;

            row = (slot - 1) / 3;
            col = (slot - 1) % 3;

            if (isValidMove(board, row, col)) {
                placeMove(board, row, col, computerSymbol);
                System.out.println("Computer chose slot: " + slot);
                break;
            }
        }
    }

    // UC8: Check Win
    public static boolean checkWin(char[][] board, char symbol) {

        // Rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == symbol &&
                    board[i][1] == symbol &&
                    board[i][2] == symbol) {
                return true;
            }
        }

        // Columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] == symbol &&
                    board[1][j] == symbol &&
                    board[2][j] == symbol) {
                return true;
            }
        }

        // Diagonals
        if (board[0][0] == symbol &&
                board[1][1] == symbol &&
                board[2][2] == symbol) {
            return true;
        }

        if (board[0][2] == symbol &&
                board[1][1] == symbol &&
                board[2][0] == symbol) {
            return true;
        }

        return false;
    }

    // UC8: Check Draw
    public static boolean isBoardFull(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') {
                    return false;
                }
            }
        }
        return true;
    }

    // UC1: Print Board
    public static void printBoard(char[][] board) {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}