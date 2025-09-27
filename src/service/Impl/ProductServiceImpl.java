package service.Impl;

import database.Database;
import model.Product;
import service.ProductService;

import java.util.List;

public class ProductServiceImpl implements ProductService {
    @Override
    public void saveProduct(Product product) {
        Database.products.add(product);
    }

    @Override
    public List<Product> getAllProduct() {
        return Database.products;
    }

    @Override
    public Product getByIdProduct(Long id) {

        try {
            for (Product product : Database.products) {
                if (product.getId().equals(id)) {
                    return product;
                } else {
                    throw new RuntimeException("Not found!");

                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
    @Override
    public void updateProduct(Long upId, Product newProduct) {
        try {
            for (Product product : Database.products) {
                if (product.getId().equals(upId)){
                    product.setName(newProduct.getName());
                    product.setPrice(newProduct.getPrice());
                    product.setCharacter(newProduct.getCharacter());
                    product.setCategory(newProduct.getCategory());
                    System.out.println("Success update!");
                }else {
                    throw new RuntimeException("Product not found with id: " + upId);
                }
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }

    @Override
    public Product searchByProductName(Product nameProd) {
        for (Product product : Database.products) {
            if (product.getName().equalsIgnoreCase(nameProd.getName())) {
                return product;
            }
        }
        return null;

    }

    @Override
    public void deleteByProduct(Long id) {
        try {
            if (id == null || id < 0){
                throw new RuntimeException("Id nol je ters san bolboit gangirbash!");
            }
            Product deleteProduct = getByIdProduct(id);
            Database.products.remove(deleteProduct);
            System.out.println("Success delete!");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }
}
