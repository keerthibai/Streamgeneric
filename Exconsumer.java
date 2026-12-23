package stream.G;

import java.util.function.Consumer;

public class Exconsumer {

    static void display(String name) {
        System.out.println(name);
    }

    public static void main(String[] args) {
        Consumer<String> c = Exconsumer::display;
        c.accept("keerthi");
    }
}