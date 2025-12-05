package functionalInterface1;

import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class FunctionalInterfaceMain3 {
    public static void main(String[] args) {
        System.out.println("-----Consumer(매개변수 O ,리턴값 X )------");
        Consumer<Integer> consumer1=new Consumer<Integer>() {
            @Override
            public void accept(Integer t) {
                System.out.println(t);
                
            }
        };
        consumer1.accept(123);
        Consumer<Integer> consumer2=(x)->{
            System.out.println(x);
        };
        consumer2.accept(123);
        System.out.println("-----Supplier(매개변수 X ,리턴값 O )------");
        Supplier<Integer> supplier1=new Supplier<Integer>() {
            @Override
            public Integer get() {
                // TODO Auto-generated method stub
                return new Random().nextInt(10);
            }
        };
        System.out.println(supplier1.get());
     
        Supplier<Integer> supplier2=()->{
            return new Random().nextInt(100);
        };
        System.out.println(supplier2.get());


        System.out.println("-----Function(매개변수 O ,리턴값 O )------");
        Function<String,Integer> function1=new Function<String,Integer>() {
            @Override
            public Integer apply(String str) {
                return Integer.parseInt(str);
            }
        };
        System.out.println(function1.apply("342342") + 111111);


        System.out.println("-----Operator(매개변수 O ,리턴값 O )------");

        System.out.println("-----Predicate(매개변수 O ,리턴값 true,false )------");
        
        

        
    }
}
