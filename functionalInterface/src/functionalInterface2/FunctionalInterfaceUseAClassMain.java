package functionalInterface2;

import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.LongConsumer;
import java.util.function.Supplier;

public class FunctionalInterfaceUseAClassMain {
    public static void main(String[] args) {
        /*
        :: (method reference operator)
        */
        System.out.println("------매개변수 없는생성자호출을통한객체얻기-----");
        // 매개변수 없는생성자호출을통한객체얻기
        Supplier<A> supplier1=new Supplier<A>() {
            @Override
            public A get() {
                return new A();
            }
        };
        System.out.println(supplier1.get());
        Supplier<A> supplier2=()->new A();
        System.out.println(supplier2.get());
        Supplier<A>  supplier3=A::new;
        System.out.println(supplier3.get());
         System.out.println("------매개변수 있는생성자호출을통한객체얻기-----");
        // int값을줄테니 매개변수있는A생성자호출해서객체얻기
        IntFunction<A> intFunction1=new IntFunction<A>() {
            @Override
            public A apply(int i) {
                return new A(i);
            }
        };
        System.out.println(intFunction1.apply(1));
        IntFunction<A> intFunction2=i->new A(i);
        System.out.println(intFunction2.apply(1));
        IntFunction<A> intFunction3=A::new;
        System.out.println(intFunction3.apply(1));
        /************ 람다식안에서 A 클래스 static 메쏘드사용 ********** */
        IntConsumer intConsumer1= x->A.ma(x);
        intConsumer1.accept(12234);
        IntConsumer intConsumer2=A::ma;
        intConsumer2.accept(12234);
        /************ 람다식안에서 A 클래스 inatance 메쏘드사용 ********** */
        A a=new A();
        LongConsumer longConsumer1=x->a.mb(x);
        longConsumer1.accept(12345L);
        
        LongConsumer longConsumer2=a::mb;
        longConsumer2.accept(12345L);

         /************ 람다식안에서 System.out 메쏘드사용 ********** */
        LongConsumer longConsumer4 = x-> System.out.println(x);
        longConsumer4.accept(12345L);
        LongConsumer longConsumer5 = System.out::println;
        longConsumer5.accept(12345L);

    }
}
