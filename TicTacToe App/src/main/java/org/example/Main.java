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

        if (toss == 0) {
            userSymbol = 'X';
            computerSymbol = 'O';
            System.out.println("User plays first");
        } else {
            userSymbol = 'O';
            computerSymbol = 'X';
            System.out.println("Computer plays first");
        }

        System.out.println("User Symbol: " + userSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);

        // UC5: Input + Validation
        int row, col;

        while (true) {
            int userSlot = getUserInput();

            row = (userSlot - 1) / 3;
            col = (userSlot - 1) % 3;

            if (isValidMove(board, row, col)) {
                break;
            } else {
                System.out.println("Invalid move! Try again.");
            }
        }

        // UC6: Place move
        placeMove(board, row, col, userSymbol);

        System.out.println("\nBoard after move:");
        printBoard(board);
    }

    // UC3
    public static int getUserInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter slot (1-9): ");
        return scanner.nextInt();
    }

    // UC5
    public static boolean isValidMove(char[][] board, int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }
        return board[row][col] == '-';
    }

    // UC6
    public static void placeMove(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // UC1
    public static void printBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}