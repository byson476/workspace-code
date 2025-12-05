package functionalInterface1;

import java.util.Random;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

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

        Function<String,Integer> function2=(str)->Integer.parseInt(str);
        System.out.println(function2.apply("342342"));

        Function<String,String> function3=str->str.toUpperCase();
        System.out.println(function3.apply("lowercase"));

        System.out.println("-----Operator(매개변수 O ,리턴값 O )------");
        UnaryOperator<Integer> operator1=new UnaryOperator<Integer>() {
            @Override
            public Integer apply(Integer num) {
                return num*num;
            }
        };
        System.out.println(operator1.apply(3));
        UnaryOperator<Integer> operator2=num->num*num;
        System.out.println(operator2.apply(23));
        
        BinaryOperator<Double> operator3=new BinaryOperator<Double>() {
            @Override
            public Double apply(Double no1, Double no2) {
                // TODO Auto-generated method stub
                return no1*no2;
            }
        };
        System.out.println(operator3.apply(1.3, 4.7));
        BinaryOperator<Double> operator4=(no1,no2)->no1*no2;
        System.out.println(operator4.apply(134.345654, 4.76634));

        System.out.println("-----Predicate(매개변수 O ,리턴값 true,false )------");
        Predicate<String> predicate1=new Predicate<String>() {
            @Override
            public boolean test(String str) {
                return str.length() > 5;
            }
        };
        
        System.out.println(predicate1.test("guard"));
        System.out.println(predicate1.test("kimguard"));
        Predicate<String> predicate2 = str->str.length()>5;
        System.out.println(predicate2.test("kimguard"));
        System.out.println(predicate2.test("peach"));

       Predicate<Integer> predicate3=num->num%2==0;
       System.out.println(predicate3.test(1));
       System.out.println(predicate3.test(2));

        
    }
}
