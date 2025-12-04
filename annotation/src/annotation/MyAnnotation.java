package annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE,ElementType.METHOD})
public @interface MyAnnotation {
    String value() default "/";
    String name() default "";
    int no() default 0;
    double weight() default 0.0;
    String[] basePackages() default {};
    boolean required() default false;
}
