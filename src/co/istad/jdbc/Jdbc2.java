package co.istad.jdbc;

import co.istad.jdbc.config.DatabaseConfig;
import co.istad.jdbc.model.Product;
import co.istad.jdbc.service.ProductService;
import co.istad.jdbc.service.ProductServiceImpl;
import co.istad.jdbc.util.InputUtil;
import co.istad.jdbc.util.View;

import java.math.BigDecimal;
import java.util.List;

public class Jdbc2 {
    public static void main(String[] args) {
        DatabaseConfig.init();
        ProductService productService = new ProductServiceImpl();


        do {
            View.printMenu();
            int menu = InputUtil.getInteger("Enter Your Option");

            switch (menu) {
                case 0 -> System.exit(0);
                case 1 -> {
                    try {
                        List<Product> productList = productService.findAll();
                        View.printProductList(productList);
                    } catch (RuntimeException e) {
                        View.printHeader(e.getMessage());
                    }
                }
                case 2 -> {
                }
                case 3 -> {
                    String code = InputUtil.getText("Enter Code: ");
                    String name = InputUtil.getText("Enter Name: ");
                    BigDecimal price = InputUtil.getMoney("Enter Price: ");
                    Integer qty = InputUtil.getInteger("Enter QTY: ");

                    Product product = new Product(code,name,price,qty,true);
                    try{
                        productService.save(product);
                        View.printHeader("Product saved successfully..!");
                    }catch (RuntimeException e){
                        View.printHeader(e.getMessage());
                    }
                }
                default -> System.out.println("Invalid Option Please Try Again");
            }
        }while (true);
    }
}
