package co.istad.jdbc.dao;

import co.istad.jdbc.model.Product;
import co.istad.jdbc.service.ProductServiceImpl;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface ProductDao {

    List<Product> findAll() throws SQLException;

    int save(Product product) throws SQLException;

    int updateByCode(String code, Product product) throws SQLException;

    Optional<Product> findByCode(String code) throws SQLException;

    boolean existByCode(String code) throws SQLException;

    int deleteByCode(String code) throws SQLException;


}
