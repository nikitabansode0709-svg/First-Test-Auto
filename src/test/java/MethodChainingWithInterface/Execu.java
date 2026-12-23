package MethodChainingWithInterface;

public class Execu {

    public static void main(String[] args) {
        System.out.println("---------Without method chaining----------");
        Inter_C x = new Test();
        Inter_B y = x.close();
        Inter_A z = y.Open();


        System.out.println("--------Method Chaining----------");
        Inter_C a = new Test();
        a.close().Open().window();
        char c = a.close().Open().Door().charAt(3);
        String g = a.close().Open().Door();

    }
}
