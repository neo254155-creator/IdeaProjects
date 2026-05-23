import java.util.*;

class Factorial {
    public static int calculateFactorial(int n) {
        int factorial = 1;
        for (int i = n; i >= 1; i--) {
            factorial *= i;
        }
        return factorial;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int factorial = calculateFactorial(n);
        System.out.println("FACTORIAL IS " + factorial);
    }
}
