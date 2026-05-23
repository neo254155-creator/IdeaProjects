import java.util.*;

public class mq1 {
    static void isPrime(int n) {
        if (n <= 1) {
            System.out.println("Not a prime");
            return;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                System.out.println("Not a prime");
                return;
            }
        }
        System.out.println("Number is prime");
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        isPrime(n);
        System.out.println(n);
    }
}

