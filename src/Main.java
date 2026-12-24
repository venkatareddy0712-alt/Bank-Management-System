import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

public class Main {
    public static void main(String[] args) {
        try {
            // Get the path to index.html
            String webDir = System.getProperty("user.dir") + File.separator + "web";
            File indexFile = new File(webDir + File.separator + "index.html");
            
            if (!indexFile.exists()) {
                System.err.println("Error: index.html not found in 'web' directory");
                System.err.println("Please ensure the web directory exists and contains index.html");
                return;
            }
            
            // Open the HTML file in the default browser
            if (Desktop.isDesktopSupported()) {
                Desktop desktop = Desktop.getDesktop();
                if (desktop.isSupported(Desktop.Action.BROWSE)) {
                    URI uri = indexFile.toURI();
                    desktop.browse(uri);
                    
                    System.out.println("Bank Management System started successfully!");
                    System.out.println("The application should now open in your default browser.");
                    System.out.println("If the browser doesn't open automatically, navigate to:");
                    System.out.println(uri.toString());
                    System.out.println("\nNote: This is a simple demonstration using local HTML files.");
                    System.out.println("For full functionality, you need to:");
                    System.out.println("1. Set up MySQL database 'bankdb' using the schema.sql file");
                    System.out.println("2. Configure the database connection in src/util/DBConnection.java");
                    System.out.println("3. Implement a proper web server or REST API to connect HTML with Java backend");
                    
                } else {
                    System.err.println("Error: Browser action not supported on this system");
                    System.out.println("Please open the following file in your browser manually:");
                    System.out.println(indexFile.getAbsolutePath());
                }
            } else {
                System.err.println("Error: Desktop not supported on this system");
                System.out.println("Please open the following file in your browser manually:");
                System.out.println(indexFile.getAbsolutePath());
            }
            
        } catch (IOException e) {
            System.err.println("Error opening browser: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
