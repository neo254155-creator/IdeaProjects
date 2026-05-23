import java .util.*;
public class arr2 {
    public static void main(String args[]) {
        int A[] = {9, 35, 6, 9, 7, 5, 5, 7};
        int max;
        max = A[0];
        for (int i = 0; i < A.length; i++) {
            if (max < A[i]) {
                max = A[i];
            }
                System.out.println("max is" + max);
            }

    }
}