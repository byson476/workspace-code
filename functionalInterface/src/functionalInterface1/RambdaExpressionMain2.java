package functionalInterface1;

public class RambdaExpressionMain2 {
    public static void main(String[] args) throws Exception {
        A a = () -> {
            System.out.println("A.m()메쏘드구현");
        };
        a.m();
        // 인자타입을 사용하지않음
        B b = (str) -> {
            System.out.println("B.m()메쏘드구현" + str);
        };
        b.m("인자문자열");

        C c = () -> {
            System.out.println("C.m()메쏘드구현");
            return "c";
        };
        System.out.println(c.m());

        D d = (x, y) -> {
            System.out.println("D.m()메쏘드구현");
            return x + y;
        };
        System.out.println(d.m(11, 22));

    }
}
