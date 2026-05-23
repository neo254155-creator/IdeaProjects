import java.io.*;
public class SC1 implements Serializable{
    public static void main (String args[]) throws IOException {
        float ft[]={22.2f,34.4f,67.4f,};
        try (FileOutputStream fos = new FileOutputStream("C:\\Users\\Aditya\\STD_B");
             DataOutputStream oos = new DataOutputStream(fos)) {
            oos.writeInt(ft.length);
            for (float f : ft) {
                oos.writeFloat(f);
            }
            oos.close();
            fos.close();
        }
        try (FileInputStream fis = new FileInputStream("C:\\Users\\Aditya\\STD_B");
             DataInputStream ois = new DataInputStream(fis)) {
            ois.readInt();
             int length=ft.length;
             for(int i=0;i<length;i++){
                System.out.println((float)ois.readFloat());
             }
            ois.close();
            fis.close();


           }
        }
    }
    

