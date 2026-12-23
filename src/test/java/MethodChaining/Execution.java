package MethodChaining;

public class Execution {

    public static void main(String[] args) {

        System.out.println("-----Without method chaining-----");
        Gyama x = new Gyama();

        Beta y = x.set();

        Alpha z = y.demo();

        z.test();

        System.out.println("---With method chaining---");
        Gyama a = new Gyama();
        a.set().demo().test();

        int d = a.set().demo().get();

        Alpha f = a.set().demo();

    }
}
