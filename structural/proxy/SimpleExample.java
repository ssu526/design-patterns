package structural.proxy;

import java.util.Arrays;
import java.util.List;

public class SimpleExample {
    public static void main(String[] args) {
        Internet internet = new InternetProxy();
        internet.connectTo("google.com");
        internet.connectTo("youtube.com");
    }
}

// Subject interface
interface Internet {
    void connectTo(String website);
}

// Real object
class RealInternet implements Internet {
    @Override
    public void connectTo(String website) {
        System.out.println("Connecting to: " + website);
    }
}

// Proxy
class InternetProxy implements Internet {
    private RealInternet realInternet = new RealInternet();

    private static final List<String> blockedSites = 
        Arrays.asList("facebook.com", "youtube.com");

    @Override
    public void connectTo(String website) {
        if(blockedSites.contains(website)){
            System.out.println("Access denied");
            return;
        }
        System.out.println("Proxy: logging access to: " + website);
        realInternet.connectTo(website);
    }
}