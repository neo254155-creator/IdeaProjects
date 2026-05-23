import java.util.Arrays;

public class mq3 {


    static void intReverse(int n) {
        while (n > 0) {
            int r = n % 10;
            n = n / 10;
            System.out.print(r);
        }
        System.out.println();
    }


    static int[] intReverse(int A[]) {
        int B[] = new int[A.length];
        for (int i = A.length - 1, j = 0; i >= 0; i--, j++) {
            B[j] = A[i];
        }
        return B;
    }

    public static void main(String args[]) {
        int P[] = {3, 34, 67, 3};


        int[] S = intReverse(P);
        System.out.println("Reversed array: " + S
        );

    }
}