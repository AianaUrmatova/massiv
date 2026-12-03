package lab12;

import java.util.Scanner;

public class CheckToArray2D {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            int rows1 = scanner.nextInt();
            int cols1 = scanner.nextInt();

            int[][] a = new int[rows1][cols1];

            for (int i = 0; i < rows1; i++) {
                for (int j = 0; j < cols1; j++) {
                    a[i][j] = scanner.nextInt();
                }
            }

            int rows2 = scanner.nextInt();
            int cols2 = scanner.nextInt();

            int[][] b = new int[rows2][cols2];

            for (int i = 0; i < rows2; i++) {
                for (int j = 0; j < cols2; j++) {
                    b[i][j] = scanner.nextInt();
                }
            }

            boolean equal = true;

            if (rows1 != rows2 || cols1 != cols2) {
                equal = false;
            } else {
                for (int i = 0; i < rows1; i++) {
                    for (int j = 0; j < cols1; j++) {
                        if (a[i][j] != b[i][j]) {
                            equal = false;
                        }
                    }
                }
            }

            System.out.println("Equal: " + equal);
        }
    }
