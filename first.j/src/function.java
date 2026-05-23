import java.util.*;  // Corrected import statement

class Function {
    public static int calculateProduct(int a, int b) {  // Added return type 'int' and fixed syntax
        int product = a * b;  // Added '=' for assignment
        return product;
    }

    public static void main(String[] args) {  // Fixed main method syntax
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();  // Added semicolon
        int b = sc.nextInt();
        int product = calculateProduct(a, b);
        System.out.println("Product of 2 numbers is: " + product);
    }
}