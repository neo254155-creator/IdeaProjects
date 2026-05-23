import java.util.*;
class loopNESTED {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        for (int i = 1; i <= 5; i++) {

            for(int j=1;j<=5;j++){
                System.out.print(i+" ");

            }
            System.out.println("");
        }
    }
}

class pattern {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any digit");
        int n = sc.nextInt();
        for (int i = 1; i <= n ; i++) {
            for (int j = 1; j <= n ; j++) {
                System.out.print((i+j)+" ");

            }
            System.out.println("");
        }
    }
}

class pattern1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any digit");
        int n = sc.nextInt();
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
System.out.println(" ");
        }

    }
}

class pattern3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any digit");
        int n = sc.nextInt();
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=n;j++)
            {
                if(i+j>n)
                    System.out.print(("* "));
                else
                    System.out.print("  ");
            }

            System.out.println("");

        }
    }
}

class pattern4 {
    public static void main(String args[]) {
        for (int i = 1; i <= 5; i++)
        {
            for (int j = 1; j <= 5-i; j++)
            {
                System.out.print("  ");
            }
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}



