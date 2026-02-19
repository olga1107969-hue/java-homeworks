package repository;

import model.Product;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Реализация репозитория товаров, использующая HashMap.
 */
public class ProductRepositoryMap implements ProductRepository {
    private Map<Long, Product> memoryStorage = new HashMap<>();
    private long currentId;

    @Override
    public List<Product> getAll() {
        return memoryStorage.values().stream().toList();
    }

    @Override
    public Product save(Product product) {
        product.setId(++currentId);
        memoryStorage.put(product.getId(), product);
        return product;
    }

    @Override
    public Product update(Product product) {
        Product productToUpdate = memoryStorage.get(product.getId());
        if (productToUpdate == null) return null;

        productToUpdate.setTitle(product.getTitle());
        productToUpdate.setDescription(product.getDescription());
        productToUpdate.setPrice(product.getPrice());
        productToUpdate.setStockQuantity(product.getStockQuantity());
        productToUpdate.setStatus(product.getStatus());
        productToUpdate.setCategory(product.getCategory());
        productToUpdate.setImageUrl(product.getImageUrl());

        return productToUpdate;
    }

    @Override
    public Product getById(long id) {
        return memoryStorage.getOrDefault(id, null);
    }

    @Override
    public Product delete(long id) {
        return memoryStorage.remove(id);
    }
}

