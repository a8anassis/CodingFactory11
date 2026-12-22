package gr.aueb.cf.ch13;

public class OnlyOneCodingFactory {
    private final static OnlyOneCodingFactory instance = new OnlyOneCodingFactory();

    private OnlyOneCodingFactory() {

    }

    public static OnlyOneCodingFactory getInstance() {
        return instance;
    }

    public void sayHello() {
        System.out.println("Hello Coding");
    }
}
