package lab12;

import java.util.Scanner;

public class SumAvarage {
    static void main(){

                Scanner scanner = new Scanner(System.in);
                int n = scanner.nextInt();

                int[] array = new int[n];
                int sum = 0;

                for (int i = 0; i < array.length; i++) {
                    array[i] = scanner.nextInt();
                    sum = sum + array[i];
                }

                double average = (double) sum / array.length;

                System.out.println("Sum: " + sum);
                System.out.println("Average: " + average);
            }
        }


