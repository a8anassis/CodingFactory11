package gr.aueb.cf.ch13;

public class OnlyOneCfMain {

    public static void main(String[] args) {
        OnlyOneCodingFactory singletonFactory = OnlyOneCodingFactory.getInstance();
        OnlyOneCodingFactory singletonFactory2 = OnlyOneCodingFactory.getInstance();

        singletonFactory.sayHello();
        singletonFactory2.sayHello();
    }
}
