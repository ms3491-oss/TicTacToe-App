package org.example;
import java.util.Random;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {



            public static void main(String[] args) {

                // UC1: Create board
                char[][] board = new char[3][3];

                // Initialize board
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        board[i][j] = '-';
                    }
                }

                // Print board
                System.out.println("Initial Board:");
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        System.out.print(board[i][j] + " ");
                    }
                    System.out.println();
                }

                // UC2: Toss
                Random rand = new Random();
                int toss = rand.nextInt(2); // 0 or 1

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

                // Display result
                System.out.println("\nToss Result:");
                System.out.println("User Symbol: " + userSymbol);
                System.out.println("Computer Symbol: " + computerSymbol);
                System.out.println("First Turn: " + currentPlayer);
            }
        }