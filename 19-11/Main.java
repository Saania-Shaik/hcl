
import java.util.*;
import java.util.stream.*;
class Order {
    int orderId;
    String customerName;
    String product;
    String category;
    double amount;
    String status;
    String city;
    Order(int orderId, String customerName,
          String product, String category,
          double amount, String status, String city) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.product = product;
        this.category = category;
        this.amount = amount;
        this.status = status;
        this.city = city;
    }

    @Override
    public String toString() {
        return "ID: " + orderId +
               ", Customer: " + customerName +
               ", Product: " + product +
               ", Category: " + category +
               ", Amount: " + amount +
               ", Status: " + status +
               ", City: " + city;
    }
}

public class Main {

    public static void main(String[] args) {

        List<Order> orders = Arrays.asList(

            new Order(1, "Ravi", "Laptop", "Electronics", 50000, "Delivered", "Guntur"),
            new Order(2, "Raj", "Shirt", "Clothing", 1500, "Pending", "Vijayawada"),
            new Order(3, "Kiran", "Mobile", "Electronics", 30000, "Delivered", "Guntur"),
            new Order(4, "Arjun", "Shoes", "Fashion", 2500, "Pending", "Hyderabad"),
            new Order(5, "Sai", "Watch", "Fashion", 6000, "Delivered", "Vijayawada")
        );

        orders.stream()
              .filter(o -> o.amount > 5000 && o.status.equals("Delivered"))
              .forEach(System.out::println);

        orders.stream()
              .sorted(Comparator.comparingDouble(o -> o.amount))
              .forEach(System.out::println);

        orders.stream()
              .mapToDouble(o -> o.amount)
              .max()
              .ifPresent(System.out::println);

        orders.stream()
              .mapToDouble(o -> o.amount)
              .min()
              .ifPresent(System.out::println);

        double total = orders.stream()
                             .mapToDouble(o -> o.amount)
                             .sum();

        System.out.println("Total Sales: " + total);

        long count = orders.stream()
                           .count();

        System.out.println("Total Orders: " + count);

        Map<String, List<Order>> categoryGroup =
            orders.stream()
                  .collect(Collectors.groupingBy(o -> o.category));

        System.out.println(categoryGroup);

        Map<String, List<Order>> cityGroup =
            orders.stream()
                  .collect(Collectors.groupingBy(o -> o.city));

        System.out.println(cityGroup);

        double average = orders.stream()
                               .mapToDouble(o -> o.amount)
                               .average()
                               .orElse(0);

        System.out.println("Average Amount: " + average);

    }
}
