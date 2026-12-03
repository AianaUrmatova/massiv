package lab12;

import java.util.Scanner;

public class SmallestElement {
        static void main() {


            Scanner sc = new Scanner(System.in);
            int[] array = new int[3];
            for (int i = 0; i <array.length ; i++) {
                array[i] = sc.nextInt();

            }
            int min = array[0];
            for (int i = 0; i < array.length ; i++) {
                if (array[i] < min){
                    min = array[i];

                }

            }
            System.out.println("Minimum is : " + min);
        }

    }
