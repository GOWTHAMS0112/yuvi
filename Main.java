import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = 0;

        while (true) {
            System.out.print("Enter array size (for NxN array): ");
            try {
                size = Integer.parseInt(scanner.nextLine());
                if (size <= 0) {
                    System.out.println("Enter a positive integer.");
                    continue;
                }
                break;
            } catch (Exception ex) {
                System.out.println("Invalid input. Enter a number.");
            }
        }

        int[][] matrix = new int[size][size];
        Random randomObj = new Random();

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                matrix[row][col] = 2 * (randomObj.nextInt(10) + 1);
            }
        }

        System.out.println("\nGenerated 2D array:\n");
        printHeader(size);
        printGrid(matrix, size, -1);

        int highlight = 0;
        while (true) {
            System.out.print("\nEnter a number to highlight (even number 2–20): ");
            try {
                highlight = Integer.parseInt(scanner.nextLine());
                if (highlight >= 2 && highlight <= 20 && highlight % 2 == 0)
                    break;

            } catch (Exception ex) {
                System.out.println("Invalid entry. Try again.");
            }
        }

        System.out.println("\nArray with " + highlight + " highlighted:\n");
        printHeader(size);
        int result = printGrid(matrix, size, highlight);

        System.out.println("\nNumber " + highlight + " appeared " + result + " time(s)");
    }

    public static void printHeader(int size) {
        System.out.print("    ");
        for (int index = 0; index < size; index++)
            System.out.printf("%02d  ", index);
        System.out.println();

        System.out.print("    ");
        for (int index = 0; index < size; index++)
            System.out.print("+----");
        System.out.println("+");
    }

    public static int printGrid(int[][] matrix, int size, int highlightValue) {
        int occurrences = 0;

        for (int row = 0; row < size; row++) {
            System.out.printf("%02d  ", row);

            for (int col = 0; col < size; col++) {
                System.out.print("| ");

                if (matrix[row][col] == highlightValue) {
                    System.out.printf("[%d] ", matrix[row][col]);
                    occurrences++;
                } else {
                    System.out.printf("%2d  ", matrix[row][col]);
                }
            }

            System.out.println("|");

            System.out.print("    ");
            for (int col = 0; col < size; col++)
                System.out.print("+----");
            System.out.println("+");
        }

        return occurrences;
    }
}
