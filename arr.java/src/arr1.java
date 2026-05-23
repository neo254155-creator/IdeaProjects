
import java .util.*;
public class arr1 {
    public static void main(String args[]) {
        int A[] = {5, 6, 8, 2, 54, 7,};
        System.out.println("enter any value");
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();

        for (int i = 0; i < A.length; i++) {
            if (x == A[i]) {
                System.out.println("found at index" + A[i]);
            }
        }
    }
}



