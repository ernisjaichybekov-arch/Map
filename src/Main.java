import database.GenerateID;
import enums.Category;
import model.Product;
import service.CharactersService;
import service.Impl.CharactersServiceImpl;
import service.Impl.ProductServiceImpl;
import service.ProductService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scInt = new Scanner(System.in);
        Scanner scStr = new Scanner(System.in);

        ProductService productService = new ProductServiceImpl();
        CharactersService charactersService = new CharactersServiceImpl();

        while (true) {
            System.out.println("""
                    ~~~~~~~~~~~~ MENU ~~~~~~~~~~
                    1.saveProduct
                    2.getAllProduct
                    3.getByIdProduct
                    4.updateProduct
                    5.searchByProductName
                    6.deleteByProduct
                    0.exit
                    ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
                    """);

            System.out.print("Select action: ");
            int choice = scInt.nextInt();

            switch (choice) {
                case 1 -> {
                    Product product = new Product();
                    product.setId(GenerateID.genCharactersId());

                    System.out.print("Write name: ");
                    product.setName(scStr.nextLine());

                    System.out.println("Write price: ");
                    product.setPrice(scInt.nextInt());

                    System.out.println("Write category (PHONE,LAPTOP,SMARTWATCH): ");
                    product.setCategory(Category.valueOf(scStr.nextLine().toUpperCase()));

                    productService.saveProduct(product);
                    System.out.println("Product saved!!!");
                }

                case 2 -> {
                    System.out.println("GET ALL: " + productService.getAllProduct());
                }

                case 3 -> {
                    System.out.print("Enter product ID: ");
                    Long id = scInt.nextLong();
                    System.out.println(productService.getByIdProduct(id));
                }

                case 4 -> {
                    System.out.print("Enter category ID to update: ");
                    Long updateId = scInt.nextLong();
                    scStr.nextLine();

                    Product newProduction = productService.getByIdProduct(updateId);
                    newProduction.setId(updateId);

                    System.out.print("Enter new name: ");
                    newProduction.setId(updateId);
                    scStr.nextLine();

                    System.out.print("Enter new price: ");
                    newProduction.setPrice(scInt.nextInt());

                    System.out.println("Enter new category (PHONE,LAPTOP,SMARTWATCH): ");
                    newProduction.setCategory(Category.valueOf(scStr.nextLine().toUpperCase()));

                    productService.updateProduct(updateId, newProduction);
                }


                case 5 -> {
                    System.out.print("Enter product search name: ");
                    String name = scStr.nextLine();
                    Product foudn = productService.searchByProductName(new Product(null,null,name,null,0));
                    System.out.println(foudn != null ? foudn : "Product not fount!");
                }

                case 6 -> {
                    System.out.println("Enter product ID: ");
                    Long deleteId = scInt.nextLong();
                    productService.deleteByProduct(deleteId);
                }

                case 0 -> {
                    System.out.println("BYE!");
                    return;
                }

                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }
}