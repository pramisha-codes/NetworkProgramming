import java.net.*;
import java.io.*;

public class ClientSide {
    public static void main(String[] args) throws IOException {
        Socket s = new Socket("192.168.1.143", 5000);

        DataOutputStream dout =new DataOutputStream(s.getOutputStream());
         dout.writeUTF("Hello Server");
        dout.flush();
        dout.close();
        s.close();
    }
}