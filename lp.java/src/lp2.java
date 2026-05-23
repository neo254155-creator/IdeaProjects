import java.util.*;
class loop2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any digit");
        int n = sc.nextInt();
        int count=0;
        while (n > 0) {
            n=n/10;
            count++;

        }

        System.out.println(count);
    }
}