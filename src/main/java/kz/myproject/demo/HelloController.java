package kz.myproject.demo;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
public class HelloController {

    private final List> clothes = List.of(
        Map.of("id", 1, "name", "Оверсайз худи графит", "category", "Худи", "price", 19500, "sizes", List.of("S", "M", "L", "XL"), "emoji", "🧥"),
        Map.of("id", 2, "name", "Базовая футболка Heavy", "category", "Футболки", "price", 8900, "sizes", List.of("XS", "S", "M", "L"), "emoji", "👕"),
        Map.of("id", 3, "name", "Карго брюки широкие", "category", "Брюки", "price", 24000, "sizes", List.of("S", "M", "L"), "emoji", "👖"),
        Map.of("id", 4, "name", "Бомбер демисезонный", "category", "Верхняя одежда", "price", 34500, "sizes", List.of("M", "L", "XL"), "emoji", "🧥"),
        Map.of("id", 5, "name", "Свитшот минимал", "category", "Худи", "price", 16900, "sizes", List.of("S", "M", "L"), "emoji", "👕"),
        Map.of("id", 6, "name", "Джинсы прямого кроя", "category", "Брюки", "price", 22000, "sizes", List.of("S", "M", "L", "XL"), "emoji", "👖")
    );

    private final List> orders = new ArrayList<>();

    // Каталог одежды
    @GetMapping("/products")
    public List> getProducts() {
        return clothes;
    }

    // Приём заказа из корзины
    @PostMapping("/order")
    public Map<String, String> createOrder(@RequestBody Map<String, Object> orderData) {
        orders.add(orderData);
        System.out.println("=== НОВЫЙ ЗАКАЗ ОДЕЖДЫ ===");
        System.out.println("Клиент: " + orderData.get("customer") + " | Тел: " + orderData.get("phone"));
        System.out.println("Товары: " + orderData.get("items") + " | Итого: " + orderData.get("total") + " ₸");
        return Map.of(
            "status", "success",
            "message", "Заказ принят, " + orderData.get("customer") + "! Сумма: " + orderData.get("total") + " ₸. Менеджер свяжется с вами."
        );
    }

    // Просмотр всех заказов (для проверки работы бэкенда)
    @GetMapping("/orders")
    public List> getOrders() {
        return orders;
    }
}
