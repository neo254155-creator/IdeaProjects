import java.util.*;
import java.io.*;
public class PropertyInput {
    public static void main (String args[])throws Exceptio{
        Properties  p =new Properties();
     p.setProperty("Brand", "Dell");
        p.setProperty("Processor", "i7");
        p.setProperty("OS", "Windows10");
        p.setProperty("Model", "Latitude");
        FileInputStream f=new FileInputStream("\\C:\\Users\\Aditya\\STD_B");
        p.store(f,"laptop");
        f.close();
        System.out.println(p);

    }
    
}
