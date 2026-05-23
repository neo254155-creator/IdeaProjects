import java.util.*;
class loop4 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any digit");
        int n = sc.nextInt();
        while (n > 0) {
            int r=n%10;
            n=n/10;
            System.out.print(r);
        }
    }
}
