import annotation.MyAnnotation;

@MyAnnotation(  value = "myAnnotationClass",
                name = "nameClass",
                no = 9099,
                basePackages = {"product","order"},
                required = true,
                weight = 100.9
            )
public class MyAnnotationUseClass {
    
    @MyAnnotation( value = "myAnnotationMethod",
                    name="method",
                    no=122322,
                    basePackages = {"a.b","c,d"})
    public void myAnnotationMethod(){

    }

}

