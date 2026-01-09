package co.istad.jdbc.service;

import co.istad.jdbc.dao.ProductDao;
import co.istad.jdbc.dao.ProductDaoImpl;
import co.istad.jdbc.model.Product;

import java.sql.SQLException;
import java.util.List;

public class ProductServiceImpl implements ProductService{

    private final ProductDao productDao;

    @Override
    public void deleteByCode(String code) {
        try{
            if (!productDao.existByCode(code))
                throw new RuntimeException("Product code do not exist...!");
            int affactedRow = productDao.deleteByCode(code);
            if (affactedRow < 1)
                throw new RuntimeException("Delete Operation failed...");

        } catch (SQLException e) {
            System.out.println("SQL error : "+e.getMessage());
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public void updateByCode(String code, Product product) {
        try {
            Product foundProduct = productDao.findByCode(code)
                    .orElseThrow(()-> new RuntimeException("Product code not found...!"));

            if (!product.getName().isBlank())
                foundProduct.setName(product.getName());
            if (product.getPrice() != null)
                foundProduct.setPrice(product.getPrice());
            if (product.getQty() != null)
                foundProduct.setQty(product.getQty());

            int affactedRow = productDao.updateByCode(code,foundProduct);
            if (affactedRow < 1)
                throw  new RuntimeException("Update operation failed...");

        } catch (SQLException e) {
            System.out.println("SQL error: "+e.getMessage());
            throw new RuntimeException(e.getMessage());
        }

    }

    public ProductServiceImpl(){
        productDao = new ProductDaoImpl();
    }

    @Override
    public void save(Product product) {
        try{
            int affectedRow = productDao.save(product);
            if (affectedRow < 1){
                throw new RuntimeException("Insert new record failed");
            }
        }catch (SQLException e){
            System.out.println("SQL errored: "+e.getMessage());
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Product> findAll() {
        try{
            return productDao.findAll();
        }catch (SQLException e){
            System.out.println("SQL errored: "+e.getMessage());
            throw new RuntimeException(e.getMessage());
        }
    }
}
