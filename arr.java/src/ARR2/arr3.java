import java .util.*;
class arr3{
    public static void main (String args[])
    {
        int A[]={3,4,5,3,6,4};
        int B[]=new int[6];
        for (int i=A.length-1,j=0;i>=0;i--,j++)
        {
            B[j]=A[i];

        }
        for(int j=0;j<B.length;j++ ){
            System.out.printf(B[j]+" ");
        }
    }

}

class arr5 {
    public static void main(String args[]) {
        int A[] = {3, 6, 27, 6, 5, 0};
        int B[] = new int[9];
        for (int i = 0; i < A.length; i++) {
            B[i] = A[i];
//            System.out.print(A[i]);
        }
        for (int j = 0; j < B.length; j++) {

            System.out.print(B[j]);
        }
        System.out.println();
    }
}




