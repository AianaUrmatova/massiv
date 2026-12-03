package lab12;

import java.util.Scanner;

public class DuplicateElement {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter size: ");
            int n = scanner.nextInt();

            int[] array = new int[n];

            for (int i = 0; i < n; i++) {
                array[i] = scanner.nextInt();
            }

            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    if (array[i] == array[j]) {
                        System.out.println("Duplicate: " + array[i]);
                        break;
                    }
                }
            }
        }
    }

