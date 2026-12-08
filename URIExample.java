
import java.net.URI;

public class URIExample {

    public static void main(String[] args) throws Exception {

        URI uri = new URI("mailto:teacher@college.edu");

        System.out.println("Scheme: " + uri.getScheme());

        System.out.println("Scheme-Specific Part: "
                + uri.getSchemeSpecificPart());

        System.out.println("Path: " + uri.getPath());

        System.out.println("Host: " + uri.getHost());

        System.out.println("Query: " + uri.getQuery());

        System.out.println("Fragment: " + uri.getFragment());
    }
}
