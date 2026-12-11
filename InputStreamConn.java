
import java.io.*;
import java.net.*;

public class InputStreamConn {

    public static void main(String[] args) {

        try {
            String location = "https://www.google.com";

            URL url = new URL(location);

            URLConnection conn = url.openConnection();

            InputStream is = conn.getInputStream();

            BufferedReader br =
                new BufferedReader(new InputStreamReader(is));

            br.lines().forEach(System.out::println);

            br.close();

        } catch (IOException ex) {
            System.out.println(ex);
        }
    }
}
