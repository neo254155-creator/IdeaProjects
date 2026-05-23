import java.io.*;
import java.net.*;
class Client {
    public static void main(String args[]) throws Exception {
        Socket stk = new Socket(("localhost"), 2000);

        BufferedReader keyb = new BufferedReader(new InputStreamReader(System.in));
        BufferedReader br = new BufferedReader(new InputStreamReader(stk.getInputStream()));
        PrintStream pr = new PrintStream(stk.getOutputStream());

        String msg;
        do {
            msg = keyb.readLine();
            pr.println(msg);

            msg = br.readLine();
            System.out.println("From Server: " + msg);

        } while (!msg.equals("end"));

        stk.close();
    }
}