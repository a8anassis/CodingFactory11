package gr.aueb.cf.ch13;

/**
 * Lazy initialization singleton pattern implementation.
 */
public class OnlyOneCodingFactoryLazy {

    private static OnlyOneCodingFactoryLazy instance;    // null

    private OnlyOneCodingFactoryLazy() {

    }

    public static OnlyOneCodingFactoryLazy getInstance() {
        if (instance == null) {
            instance = new OnlyOneCodingFactoryLazy();
        }
        return instance;
    }

    public void sayHello() {
        System.out.println("Hello Coding");
    }
}
