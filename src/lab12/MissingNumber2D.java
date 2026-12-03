package lab12;

import java.util.Scanner;

public class MissingNumber2D {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            int rows = scanner.nextInt();
            int cols = scanner.nextInt();

            int[][] array = new int[rows][cols];

            int sum = 0;

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    array[i][j] = scanner.nextInt();
                    sum += array[i][j];
                }
            }

            int n = rows * cols + 1;

            int total = n * (n + 1) / 2;

            int missing = total - sum;

            System.out.println("Missing: " + missing);
        }
    }

