package product;

import annotation.AutoWired;
import annotation.Service;

@Service(value = "productService")
public class ProductService {
    @AutoWired
    private ProductDao productDao;

    public ProductService() {
        System.out.println("### ProductService() 기본생성자");
    }
     @AutoWired
    public void setProductDao(ProductDao productDao) {
        System.out.println("### ProductService.setProductDao() 메쏘드호출");
        this.productDao = productDao;
    }


    public void productList(){
        System.out.println("### ProductList.productList();");
        productDao.productList();
    }
    

}
