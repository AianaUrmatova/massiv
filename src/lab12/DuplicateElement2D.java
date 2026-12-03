package lab12;

import java.util.Scanner;

public class DuplicateElement2D {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            int rows = scanner.nextInt();
            int cols = scanner.nextInt();

            int[][] array = new int[rows][cols];

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    array[i][j] = scanner.nextInt();
                }
            }

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {

                    boolean found = false;

                    for (int k = 0; k < rows; k++) {
                        for (int l = 0; l < cols; l++) {

                            if (k * cols + l > i * cols + j &&
                                    array[i][j] == array[k][l]) {
                                found = true;
                                break;
                            }
                        }

                        if (found) {
                            break;
                        }
                    }

                    if (found) {
                        System.out.println("Duplicate: " + array[i][j]);
                    }
                }
            }
        }
    }

