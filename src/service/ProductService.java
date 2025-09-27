package service;

import model.Product;

import java.util.List;

public interface ProductService {

    void saveProduct(Product product);
    List<Product> getAllProduct();
    Product getByIdProduct(Long id);
    void updateProduct(Long upId, Product newProduct);
    Product searchByProductName(Product nameProd);
    void deleteByProduct(Long id);

}
