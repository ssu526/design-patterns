package creational.singleton;

public class Singleton {
    // Single instance
    private static Singleton instance;

    // private constructor
    private Singleton() {
        System.out.println("Singleton created");
    }

    // Global access point
    public static Singleton getInstance() {
        if(instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    public void showMessage(){
        System.out.println("Hello from Singleton");
    }
    
    public static void main(String[] args){
        Singleton s1 = getInstance();
        Singleton s2 = getInstance();

        s1.showMessage();

        System.out.println(s1 == s2);
    }
}
