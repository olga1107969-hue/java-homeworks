package repository;

import model.Product;
import java.util.List;

/**
 * Интерфейс для репозитория товаров.
 */
public interface ProductRepository {
    List<Product> getAll();          // получить все товары
    Product save(Product product);   // сохранить товар
    Product update(Product product); // обновить товар
    Product getById(long id);        // найти по id
    Product delete(long id);         // удалить по id
}
