import java.util.*;
class loop3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any digit");
        int n = sc.nextInt();
        int  s=sc.nextInt();
        int r;
         s =0;
        while (n > 0) {
            r = n % 10;
            n=n/10;

            int n1 = r * r * r;
            s = s + n1;
            System.out.println(s);

        }

        }
    }
