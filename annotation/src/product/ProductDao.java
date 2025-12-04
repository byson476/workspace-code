package product;

import annotation.Repository;

@Repository(value = "productDao")
public class ProductDao{
    
    public ProductDao(){
        System.out.println("### ProductDao() 기본생성자");
    }
    public void productList(){
        System.out.println("### ProductDao.productList();");
    }
}
