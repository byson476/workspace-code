package functionalInterface1;

public class RambdaExpressionMain2 {
    public static void main(String[] args) throws Exception {
      A a=()->{
        System.out.println("A.m() 메쏘드 구현");
      };
      a.m();

      B b=(str)->{
        System.out.println("B.m() 메쏘드구현 "+str);
      }; 
      b.m("인자문자열");

    }
}
