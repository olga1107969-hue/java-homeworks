import model.Role;
import model.User;
import model.Product;
import repository.UserRepository;
import repository.UserRepositoryMap;
import repository.ProductRepository;
import repository.ProductRepositoryMap;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Демонстрационный класс для работы с магазином.
 */
public class ShopDemo {
    /**
     * Главный метод приложения.
     *
     * @param args аргументы командной строки.
     */
    public static void main(String[] args) {
        // Репозиторий пользователей
        UserRepository userRepository = new UserRepositoryMap();

        // Создание администратора
        User admin = new User(
                "admin@shop.com",
                "admin123",
                "System Administrator",
                Role.ADMIN,
                LocalDateTime.now()
        );

        // Сохраняем администратора
        userRepository.save(admin);

        // Проверка содержимого хранилища пользователей
        System.out.println("Все пользователи:");
        userRepository.getAll().forEach(System.out::println);

        // Репозиторий товаров
        ProductRepository productRepository = new ProductRepositoryMap();

        // Добавляем товары
        productRepository.save(new Product(
                "Ноутбук",
                "Игровой ноутбук",
                new BigDecimal("1200.00"),
                10,
                null,
                null,
                "laptop.jpg"
        ));

        productRepository.save(new Product(
                "Смартфон",
                "Флагманский смартфон",
                new BigDecimal("800.00"),
                20,
                null,
                null,
                "phone.jpg"
        ));

        // Проверка содержимого хранилища товаров
        System.out.println("Все товары:");
        productRepository.getAll().forEach(System.out::println);
    }
}
