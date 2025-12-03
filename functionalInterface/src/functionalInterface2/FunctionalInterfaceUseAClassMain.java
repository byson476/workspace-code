package functionalInterface2;

import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.LongConsumer;
import java.util.function.Supplier;

public class FunctionalInterfaceUseAClassMain {
    public static void main(String[] args) {
        // 매개변수 없는생성자호출을통한객체얻기
        Supplier<A> supplier1 = new Supplier<A>() {
            @Override
            public A get() {
                return new A();
            }
        };
        System.out.println(supplier1.get());
        Supplier<A> supplier2 = () -> new A();
        System.out.println(supplier2.get());
        Supplier<A> supplier3 = A::new;
        System.out.println(supplier3.get());
        // int값을줄테니 매개변수있는A생성자호출해서객체얻기
        IntFunction<A> intFunction1 = new IntFunction<A>() {
            @Override
            public A apply(int i) {
                return new A(i);
            }
        };
        intFunction1.apply(1);
        IntFunction<A> intFunction2 = i -> new A(i);
        intFunction2.apply(1);
        IntFunction<A> intFunction3 = A::new;
        intFunction3.apply(1);

        /************ 람다식안에서 A 클래스 static 메쏘드사용 ********** */
        IntConsumer intConsumer1 = x -> System.out.println(x);
        intConsumer1.accept(12234);
        IntConsumer intConsumer2 = x -> A.ma(x);
        intConsumer2.accept(12234);
        IntConsumer intConsumer3 = A::ma;
        intConsumer3.accept(12234);
        /************ 람다식안에서 A 클래스 inatance 메쏘드사용 ********** */
        LongConsumer longConsumer1 = y -> System.out.println(y);
        longConsumer1.accept(12234L);
        A a = new A();
        LongConsumer longConsumer2 = y -> a.mb(y);
        longConsumer2.accept(12234L);
        LongConsumer longConsumer3 = a::mb;
        longConsumer3.accept(12234L);
    }
}
