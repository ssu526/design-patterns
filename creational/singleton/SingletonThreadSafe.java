package creational.singleton;

public class SingletonThreadSafe {
    private static volatile SingletonThreadSafe instance;

    private SingletonThreadSafe(){}

    public static SingletonThreadSafe getInstance(){
        if(instance == null){
            synchronized(Singleton.class){
                if(instance == null) {
                    instance = new SingletonThreadSafe();
                }
            }
        }
        return instance;
    }
}

/*
volatile → ensures everyone sees the same instance
synchronized → ensures only one thread creates it
double-check → avoids locking after initialization
*/
