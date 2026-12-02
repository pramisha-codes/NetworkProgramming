import java.net.*;
import java.util.Enumeration;

public class ListInterface {

    public static void main(String[]args) throws SocketException{
        Enumeration<NetworkInterface> interfaces=NetworkInterface.getNetworkInterfaces();

        while(interfaces.has.MoreElements()){
            NetworkInterface ni = interfaces.nextElement();
            System.out.println(ni);
        }
    }
    
}
