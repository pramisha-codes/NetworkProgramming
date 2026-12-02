import java.net.*;
import java.io.*;

public class ServerSide {
    public static void main(String[] args) throws IOException {
        ServerSocket ss = new ServerSocket(4999);
        Socket s = ss.accept();
        System.out.println("Client Connected ");
       
        DataInputStream dis = new DataInputStream(s.getInputStream());
        String str = (String)dis.readUTF();
        System.out.println("Message = "+str);
          String str1 = (String)dis.readUTF();
        System.out.println("Message = "+str1);
        
        DataOutputStream dout =
  new DataOutputStream(s.getOutputStream());
        dout.writeUTF("Hello Gayatri!!!");

        ss.close();

    }
    
}

