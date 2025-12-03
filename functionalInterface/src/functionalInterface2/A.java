package functionalInterface2;

public class A {

    public A() {
        System.out.println("A() 기본생성자");
    }

    public A(int i) {
        System.out.println("A(int i) 생성자");
    }

    public static void ma(int x) {
        System.out.println("static ma int:" + x);
    }

    public void mb(long y) {
        System.out.println("mb long:" + y);
    }

    public void mc(double z) {
        System.out.println("mc double:" + z);
    }
}
