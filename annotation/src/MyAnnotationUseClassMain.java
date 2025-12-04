import java.lang.reflect.Method;

import annotation.MyAnnotation;

public class MyAnnotationUseClassMain {
    public static void main(String[] args) throws Exception {
        /***************************************************************
         * MyAnnotationUseClass 로부터 @MyAnnotation 어노테이션 객체얻기
         *************************************************************/
        
        Class<?> clazz = MyAnnotationUseClass.class;
        MyAnnotation classMyAnnotation = clazz.getAnnotation(MyAnnotation.class);
        if (classMyAnnotation != null) {
            String value = classMyAnnotation.value();
            int no = classMyAnnotation.no();
            String[] basePackages = classMyAnnotation.basePackages();

            String name = classMyAnnotation.name();
            boolean required = classMyAnnotation.required();
            System.out.println(value);
            System.out.println(no);
            for (String pacakge : basePackages) {
                System.out.println(pacakge);
            }
            System.out.println(name);
            System.out.println(required);
        }
        
         /***************************************************************
         * MyAnnotationUseClass의 myAnnotationMethod 로부터 @MyAnnotation 어노테이션 객체얻기
         *************************************************************/
        
        Method method = clazz.getDeclaredMethod("myAnnotationMethod");
        MyAnnotation methodMyAnnotation = method.getAnnotation(MyAnnotation.class);
        if (methodMyAnnotation != null) {
            String value = methodMyAnnotation.value();
            int no = methodMyAnnotation.no();
            String[] basePackages = methodMyAnnotation.basePackages();
            String name = methodMyAnnotation.name();
            boolean required = methodMyAnnotation.required();
            System.out.println(value);
            System.out.println(no);
            System.out.println(name);
            for (String pacakge : basePackages) {
                System.out.println(pacakge);
            }
            System.out.println(name);
            System.out.println(required);
        }
        
    }

}
