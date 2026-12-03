package lab12;

import java.util.Scanner;

public class MissingNumber {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = scanner.nextInt();

        int[] array = new int[n];
        int sum = 0;

        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
            sum += array[i];
        }

        int total = (n + 1) * (n + 2) / 2;

        int missing = total - sum;

        System.out.println("Missing: " + missing);
    }
}