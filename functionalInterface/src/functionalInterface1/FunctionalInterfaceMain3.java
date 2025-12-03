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
        Consumer<Integer> consumer1 = new Consumer<Integer>() {
            @Override
            public void accept(Integer t) {
                System.out.println(t);
            }
        };
        consumer1.accept(123);

        Consumer<Integer> consumer2 = (x) -> {
            System.out.println(x);
        };
        consumer2.accept(123);

        System.out.println("-----Supplier(매개변수 X ,리턴값 O )------");
        Supplier<Integer> supplier1 = new Supplier<Integer>() {
            @Override
            public Integer get() {
                return new Random().nextInt(10);
            }
        };
        System.out.println(supplier1.get());
        System.out.println(supplier1.get());
        System.out.println(supplier1.get());

        System.out.println("-----Function(매개변수 O ,리턴값 O )------");
        // 타입변환
        Function<String, Integer> function1 = new Function<String, Integer>() {
            @Override
            public Integer apply(String t) {
                return Integer.parseInt(t);
            }
        };
        System.out.println(function1.apply("337"));
        Function<String, Integer> function2 = (str) -> {
            return Integer.parseInt(str);
        };
        System.out.println(function2.apply("337"));
        Function<String, String> function3 = str -> str.toUpperCase();
        System.out.println(function3.apply("abc"));

        System.out.println("-----Operator(매개변수 O ,리턴값 O )------");
        UnaryOperator<Integer> operator1 = num -> num * num;
        System.out.println(operator1.apply(5));

        BinaryOperator<Double> operator2 = (num1, num2) -> num1 + num2;
        BinaryOperator<Double> operator3 = new BinaryOperator<Double>() {
            @Override
            public Double apply(Double num1, Double num2) {
                return num1 + num2;
            }
        };
        System.out.println(operator2.apply(1.3, 3.8));
        System.out.println(operator3.apply(1.3, 3.8));

        System.out.println("-----Predicate(매개변수 O ,리턴값 true,false )------");
        Predicate<String> predicate1 = new Predicate<String>() {
            @Override
            public boolean test(String str) {
                return str.length() > 5;
            }
        };
        System.out.println(predicate1.test("guard"));
        System.out.println(predicate1.test("kimguard"));
        Predicate<String> predicate2 = str -> str.length() > 5;
        predicate2.test("guard");
        predicate2.test("kimguard");

        Predicate<Integer> predicate3 = num -> num % 2 == 0;
        System.out.println(predicate3.test(1));
        System.out.println(predicate3.test(2));
    }
}
