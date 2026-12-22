package gr.aueb.cf.ch13;

/**
 * Eager initialization singleton pattern implementation.
 */
public class OnlyOneCodingFactoryEager {
    private final static OnlyOneCodingFactoryEager instance = new OnlyOneCodingFactoryEager();

    private OnlyOneCodingFactoryEager() {

    }

    public static OnlyOneCodingFactoryEager getInstance() {
        return instance;
    }

    public void sayHello() {
        System.out.println("Hello Coding");
    }
}
