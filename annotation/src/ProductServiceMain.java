import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import annotation.AutoWired;
import annotation.Repository;
import annotation.Service;
import product.ProductDao;
import product.ProductService;

public class ProductServiceMain {

	public static void main(String[] args) throws Exception {

		Map<String, Object> beanContainer = new HashMap<>();
		
		String serviceBeanName = null;
		String repositoryBeanName = null;
		// 패키지안의 모든 클래스를 리스트로
		List<Class<?>> classList = Arrays.asList(product.ProductDao.class, product.ProductService.class);

		for (Class<?> clazz : classList) {
			if (clazz.isAnnotationPresent(Service.class)) {
				Service service = clazz.getAnnotation(Service.class);
				serviceBeanName = service.value();
				beanContainer.put(serviceBeanName, clazz.getDeclaredConstructor().newInstance());
			}
			if (clazz.isAnnotationPresent(Repository.class)) {
				Repository repository = clazz.getAnnotation(Repository.class);
				repositoryBeanName = repository.value();
				beanContainer.put(repositoryBeanName, clazz.getDeclaredConstructor().newInstance());
			}

			// 선언된 모든 필드 (private 포함)
			for (Field field : clazz.getDeclaredFields()) {
				 if (field.isAnnotationPresent(AutoWired.class)) {
					field.setAccessible(true);
					field.set(beanContainer.get(serviceBeanName), beanContainer.get(repositoryBeanName));
				}
			}
			// 모든 public 메소드 객체얻기 (상속 포함)
			for (Method method : clazz.getMethods()) {
				if (method.isAnnotationPresent(AutoWired.class)) {
					method.invoke(beanContainer.get(serviceBeanName),beanContainer.get(repositoryBeanName));
				}
			}
		}
		System.out.println("******************************************************");
		ProductService productService=(ProductService) beanContainer.get("productService");
		productService.productList();


	}

}
