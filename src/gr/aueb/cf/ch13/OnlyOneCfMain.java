package gr.aueb.cf.ch13;

public class OnlyOneCfMain {

    public static void main(String[] args) {
        OnlyOneCodingFactoryEager singletonFactory = OnlyOneCodingFactoryEager.getInstance();
        OnlyOneCodingFactoryEager singletonFactory2 = OnlyOneCodingFactoryEager.getInstance();

        singletonFactory.sayHello();
        singletonFactory2.sayHello();
    }
}
