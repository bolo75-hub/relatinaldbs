package relationaldbs.dao;

import java.util.List;
import relationaldbs.model.Product; // Asegúrate de tener esta clase creada

public interface ProductDao {
    void createTableSQL();
    boolean insert(Product product);
    boolean delete(long id);
    void update(Product product);
    Product find(long id);
    List<Product> findAll();
}
