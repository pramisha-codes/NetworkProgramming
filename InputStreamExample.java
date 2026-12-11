
import java.net.*;
import java.io.*;

public class InputStreamExample {

    public static void main(String[] args) {

        try {
            URL u = new URL("https://www.facebook.com");

            InputStream in = u.openStream();

            int c;

            while ((c = in.read()) != -1) {
                System.out.print((char) c);
            }

            in.close();

        } catch (IOException ex) {
            System.err.print(ex);
        }
    }
}
