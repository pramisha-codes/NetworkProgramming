package IpAddress;

import java.io.IOException;
import java.net.InetAddress;

public class ReachabilityEx {
    public static void main(String[] args) {
        try {
            InetAddress address = InetAddress.getByName("8.8.8.8");

            boolean isReachable = address.isReachable(1000);

            if (isReachable) {
                System.out.println("The Device is reachable!");
            } else {
                System.out.println("The device is not reachable within the timeout");
            }
        } catch (IOException e) {
            System.out.println("An Error occurred " + e.getMessage());
        }
    }
}