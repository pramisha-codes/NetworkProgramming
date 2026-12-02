package IpAddress;
import java.net.*;

public class CompareInetAddress {
    public static void main(String[]args)throws UnknownHostException{
        InetAddress host1=InetAddress.getByName("www.google.com");
        InetAddress host2=InetAddress.getByName("google.com");

        if(host1.equals(host2)){
            System.out.println("www.google.com is the same as google.com");

        }else{
            System.out.println("www.google.com is NOT same as google.com");
        }
    }
    
}
