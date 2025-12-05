package functionalInterface1;

public class RambdaExpressionMain2 {
    public static void main(String[] args) throws Exception {
      A a=()->{
        System.out.println("A.m() 메쏘드 구현");
      };
      a.m();

      
    }
}
