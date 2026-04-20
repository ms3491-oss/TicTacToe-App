package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // UC1: Create and initialize board
        char[][] board = new char[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }

        // Print initial board
        System.out.println("Initial Board:");
        printBoard(board);

        // UC2: Toss to decide player and symbol
        Random rand = new Random();
        int toss = rand.nextInt(2);

        char userSymbol;
        char computerSymbol;
        String currentPlayer;

        if (toss == 0) {
            userSymbol = 'X';
            computerSymbol = 'O';
            currentPlayer = "User";
        } else {
            userSymbol = 'O';
            computerSymbol = 'X';
            currentPlayer = "Computer";
        }

        System.out.println("\nToss Result:");
        System.out.println("User Symbol: " + userSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
        System.out.println("First Turn: " + currentPlayer);

        // UC3: Get user input
        int userSlot = getUserInput();

        // UC4: Convert slot to row & column
        int row = (userSlot - 1) / 3;
        int col = (userSlot - 1) % 3;

        System.out.println("You selected slot: " + userSlot);
        System.out.println("Row: " + row + ", Column: " + col);
    }

    // Method to print board
    public static void printBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Method to get user input
    public static int getUserInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nEnter slot number (1-9): ");
        int slot = scanner.nextInt();
        return slot;
    }
}