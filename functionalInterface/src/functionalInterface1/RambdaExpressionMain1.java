package functionalInterface1;

public class RambdaExpressionMain1 {
    public static void main(String[] args) throws Exception {
        A a1 = new AImpl();
        A a2 = new A() {
            @Override
            public void m() {
                System.out.println("익명내부클래스.m()");
            }

        };

        A a3 = () -> {
            System.out.println("람다식.m()");
        };
        System.out.println(a1);
        a1.m();
        System.out.println(a2);
        a2.m();
        System.out.println(a3);
        a3.m();
    }
}
