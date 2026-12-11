package exceptiondemo;

public class ExceptionPropagation {

    public static void method3() {
        int a = 10 / 0;
    }

    public static void method2() {
        method3();
    }

    public static void method1() {
        method2();
    }

    public static void main(String[] args) {

        try {
            method1();
        }
        catch (ArithmeticException e) {
            System.out.println("Exception caught in main");
            System.out.println(e.getMessage());
        }
    }
}