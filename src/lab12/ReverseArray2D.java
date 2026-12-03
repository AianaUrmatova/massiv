package lab12;

public class ReverseArray2D {
    static void main(){
        int[][]a={
                {4,5,6,7},
                {6,7,4,6}
        };
        for (int i = a.length-1; i>=0 ; i--) {
            for (int j = a[i].length; j >=0 ; j--) {
                System.out.println(a[i][j]);
            }
            System.out.println();
        }
    }
}
