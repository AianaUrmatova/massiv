package lab12;

import java.util.Scanner;

public class CheckToArray {
    static void main(){
                Scanner scanner = new Scanner(System.in);
                int n = scanner.nextInt();
                int[] array1 = new int[n];
                for (int i = 0; i < array1.length; i++) {
                    array1[i] = scanner.nextInt();
                }
                int m = scanner.nextInt();
                int[] array2 = new int[m];
                for (int i = 0; i < array2.length; i++) {
                    array2[i] = scanner.nextInt();
                }
                boolean equal = true;
                if (array1.length != array2.length) {
                    equal = false;
                } else {
                    for (int i = 0; i < array1.length; i++) {
                        if (array1[i] != array2[i]) {
                            equal = false;
                            break;
                        }
                    }
                }
                System.out.println("Are arrays equal? " + equal);
            }
        }
