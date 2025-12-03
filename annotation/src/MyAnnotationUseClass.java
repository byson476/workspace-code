import annotation.MyAnnotation;

@MyAnnotation(value="myAnnotationClass",no = 100,basePackages = "product",required = false)
public class MyAnnotationUseClass {
    @MyAnnotation(value="myAnnotationMethod",no = 200,basePackages = "order",required = true)
    public void myAnnotationMethod(){

    }

}

