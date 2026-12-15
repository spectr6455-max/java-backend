cat << 'EOF' > src/main/java/kz/myproject/demo/HelloController.java
package kz.myproject.demo;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
public class HelloController {

    private final List> clothes = List.of(
        Map.of("id", 1, "name", "Oversize Hoodie Graphite", "category", "Hoodies", "price", 19500, "sizes", List.of("S", "M", "L", "XL"), "emoji", "🧥"),
        Map.of("id", 2, "name", "Heavy Basic Tee", "category", "T-Shirts", "price", 8900, "sizes", List.of("XS", "S", "M", "L"), "emoji", "👕"),
        Map.of("id", 3, "name", "Wide Cargo Pants", "category", "Pants", "price", 24000, "sizes", List.of("S", "M", "L"), "emoji", "👖"),
        Map.of("id", 4, "name", "Midseason Bomber", "category", "Outerwear", "price", 34500, "sizes", List.of("M", "L", "XL"), "emoji", "🧥"),
        Map.of("id", 5, "name", "Minimal Sweatshirt", "category", "Hoodies", "price", 16900, "sizes", List.of("S", "M", "L"), "emoji", "👕"),
        Map.of("id", 6, "name", "Straight Fit Jeans", "category", "Pants", "price", 22000, "sizes", List.of("S", "M", "L", "XL"), "emoji", "👖")
    );

    private final List> orders = new ArrayList<>();

    @GetMapping("/products")
    public List> getProducts() {
        return clothes;
    }

    @PostMapping("/order")
    public Map<String, String> createOrder(@RequestBody Map<String, Object> orderData) {
        orders.add(orderData);
        System.out.println("New order: " + orderData);
        return Map.of(
            "status", "success",
            "message", "Order received for " + orderData.get("customer") + ". Total: " + orderData.get("total")
        );
    }

    @GetMapping("/orders")
    public List> getOrders() {
        return orders;
    }
}
EOF
