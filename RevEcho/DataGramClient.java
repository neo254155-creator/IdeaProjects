import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

import javax.xml.crypto.Data;

public class DataGramClient {
    public static void main (String args[])throws Exception{
        DatagramSocket d=new DatagramSocket(2001);
        String msg="Hello";
       DatagramPacket dp=new DatagramPacket(msg.getBytes(),msg.length(),InetAddress.getByName("localhost"),2000);
        d.send(null);
    
    byte b[]=new byte[1024];
    dp=new DatagramPacket(b, 1024);
    d.receive(dp);
    
    msg=new String (dp.getData(),msg.trim());
    System.out.println("FROM SERVER"+msg);
    d.close();
    }
}
class DtaGramServe{
    public static void main (String args[])throws Exception{
        DatagramSocket d=new DatagramSocket(2000);
        byte b[]=new byte[1024];
    DatagramPacket dp=new DatagramPacket(b, 1024);
    d.receive(dp);
        String msg=new String (dp.getData()).trim();
    System.out.println("FROM CLIENT"+msg);
       StringBuilder s=new StringBuilder(msg);
       s.reverse();
        dp=new DatagramPacket(msg.getBytes(),msg.length(),InetAddress.getByName("localhost"),2001);
        d.send(null);
    }
}





