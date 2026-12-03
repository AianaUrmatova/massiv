package lab12;

import java.util.Scanner;

public class Smallest2D {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int[][] a = new int[2][3];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                a[i][j] = sc.nextInt();

            }
        }


        int min = a[0][0];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                min = a[i][j];

            }

        }
        System.out.println("min" + min);
    }
}


