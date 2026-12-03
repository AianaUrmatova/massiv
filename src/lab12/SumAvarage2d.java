package lab12;

import java.util.Scanner;

public class SumAvarage2d {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int[][] array = new int[2][3];
        int sum = 0;
        int count=0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = sc.nextInt();
                sum += array[i][j];
                count++;
            }
        }
        double average = (double) sum / count;

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
    }
}