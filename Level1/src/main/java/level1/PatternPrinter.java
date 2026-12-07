package level1;

import java.util.Scanner;

public class PatternPrinter {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int rows = 0;

        System.out.println("===== NUMBER PATTERN PRINTER =====");
        System.out.println("1. Number pyramid");
        System.out.println("2. Inverted number pyramid");
        System.out.println("3. Floyd's triangle");
        System.out.println("4. Star diamond");
        System.out.print("Select a pattern (1-4): ");
        int choice = input.nextInt();

        System.out.print("Enter the number of rows: ");
        rows = input.nextInt();

        if (rows < 1) {
            System.out.println("Number of rows should be 1 or more.");
            input.close();
            return;
        }

        switch (choice) {
            case 1:
                printPyramid(rows);
                break;
            case 2:
                printInvertedPyramid(rows);
                break;
            case 3:
                printFloydsTriangle(rows);
                break;
            case 4:
                printStarDiamond(rows);
                break;
            default:
                System.out.println("Invalid choice. Please select from 1 to 4.");
        }

        input.close();
    }

    static void printPyramid(int rows) {
        int number = 1;
        System.out.println();
        for (int row = 1; row <= rows; row++) {
            for (int space = 1; space <= rows - row; space++) {
                System.out.print("  ");
            }
            for (int col = 1; col <= row; col++) {
                System.out.print(number + " ");
                number = number + 1;
            }
            System.out.println();
        }
    }

    static void printInvertedPyramid(int rows) {
        int number = 1;
        System.out.println();
        for (int row = rows; row >= 1; row--) {
            for (int space = 1; space <= rows - row; space++) {
                System.out.print("  ");
            }
            for (int col = 1; col <= row; col++) {
                System.out.print(number + " ");
                number = number + 1;
            }
            System.out.println();
        }
    }

    static void printFloydsTriangle(int rows) {
        int number = 1;
        System.out.println();
        for (int row = 1; row <= rows; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print(number + " ");
                number = number + 1;
            }
            System.out.println();
        }
    }

    static void printStarDiamond(int rows) {
        System.out.println();
        for (int row = 1; row <= rows; row++) {
            for (int space = 1; space <= rows - row; space++) {
                System.out.print(" ");
            }
            for (int star = 1; star <= row * 2 - 1; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int row = rows - 1; row >= 1; row--) {
            for (int space = 1; space <= rows - row; space++) {
                System.out.print(" ");
            }
            for (int star = 1; star <= row * 2 - 1; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
