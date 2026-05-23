public class vararg {
    static void show(int ...A) {
        int max = A[0];
        for (int i = 0; i < A.length; i++) {
            if (A[i] > max) {
                max = A[i];
            }
         System.out.println(max);
        }
    }

    public static void main(String args[]) {
        show(999,36,45,607248);

    }
}



