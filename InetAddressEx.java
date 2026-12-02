import java.net.*;
import java.io.*;


public class InetAddressEx {

public static void main(String[] args) throws UnknownHostException {

InetAddress Address= InetAddress.getByName("www.google.com"); 
System.out.println(Address.getHostAddress());


InetAddress myAddress= InetAddress.getByName("192.168.1.144"); 
System.out.println(myAddress.getHostName());
    
}

    
}


