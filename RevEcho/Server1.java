import java.io.*;
import java.net.*;

public class Server1 {
    public static void main(String args[]) throws Exception {
        ServerSocket stk = new ServerSocket(2000);
        System.out.println("Server started...");

        Socket s = stk.accept();
        System.out.println("Client connected");

        BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintStream pr = new PrintStream(s.getOutputStream());

        String msg;
         StringBuilder B;
        do {
            msg = br.readLine();
             B = new StringBuilder(msg);
           
            B.reverse();

            pr.println(B.toString());

        } while (!msg.equals("end"));

        s.close();
        stk.close();
    }
}


