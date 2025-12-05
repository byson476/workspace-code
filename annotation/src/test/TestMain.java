package test;

public class TestMain {
    public static void main(String[] args) {
        Test test1=new TestImpl();
        test1.a();
        Test test2=new Test() {
            @Override
            public void a() {
                System.out.println(">>>2. Test.a()의구현");
            }
        };
        test2.a();

        
    }
}
