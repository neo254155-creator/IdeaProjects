import java.io.*;

public class SERIALISATION{
    int rollNo;
    String name;
    public static void main (String args[]) throws IOException {
        try (FileOutputStream fs = new FileOutputStream("C:\\Users\\Aditya\\STD_B");
             PrintStream PS = new PrintStream(fs)) {
            SERIALISATION s = new SERIALISATION();

            s.rollNo = 19;
            s.name = "Aditya";
            PS.println(s.rollNo);
            PS.println(s.name);
        }
    }
}




