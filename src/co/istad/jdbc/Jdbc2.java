package co.istad.jdbc;

import co.istad.jdbc.config.DatabaseConfig;
import co.istad.jdbc.model.Product;
import co.istad.jdbc.service.ProductService;
import co.istad.jdbc.service.ProductServiceImpl;
import co.istad.jdbc.util.InputUtil;
import co.istad.jdbc.util.View;

import java.math.BigDecimal;
import java.util.List;
import java.util.SplittableRandom;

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
                case 2 -> {}
                case 3 -> {
                    String code = InputUtil.getText("Enter Code: ");
                    String name = InputUtil.getText("Enter Name: ");
                    BigDecimal price = InputUtil.getMoney("Enter Price: ");
                    Integer qty = InputUtil.getInteger("Enter QTY: ");

                    Product product = new Product(code, name, price, qty, true);
                    try {
                        productService.save(product);
                        View.printHeader("Product saved successfully..!");
                    } catch (RuntimeException e) {
                        View.printHeader(e.getMessage());
                    }
                }
                case 4 -> {
                    View.printHeader("Update a products by code");
                    String code = InputUtil.getText("Enter Code: ");
                    String name = InputUtil.getText("Enter Name: ");
                    BigDecimal price = InputUtil.getMoney("Enter Price: ");
                    Integer qty = InputUtil.getInteger("Enter QTY: ");

                    Product product = new Product();
                    product.setName(name);
                    product.setPrice(price);
                    product.setQty(qty);

                    try {
                        productService.updateByCode(code, product);
                        View.printHeader("Products update successfully...!");
                    } catch (RuntimeException e) {
                        View.printHeader(e.getMessage());
                    }
                }
                case 5 -> {
                    View.printHeader("Delete a Product By Code");
                    String code = InputUtil.getText("Enter Code: ");

                    String confirmation = InputUtil.getText("Are you sure to delete? [ Y / N ]");
                    if (confirmation.equalsIgnoreCase("y") || confirmation.equalsIgnoreCase("yes"))
                        try{
                            productService.deleteByCode(code);
                            View.printHeader("Delete Successfully...!");
                        } catch (RuntimeException e) {
                            View.printHeader(e.getMessage());
                        }
                    else
                        View.printHeader("Delete operation cancelled..!");
                }
                default -> System.out.println("Invalid Option Please Try Again");
            }
        } while (true);
    }
}
