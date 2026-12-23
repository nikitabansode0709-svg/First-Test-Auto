package MethodChainingWithInterface;

public class Get implements Inter_A {

    public void window(){
        System.out.println("WIndow");
    }

    public String Door(){
        System.out.println("Door");
        return "Door";
    }
}
