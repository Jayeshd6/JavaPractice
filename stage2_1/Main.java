package stage2_1;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

class Customer {
    int id;
    String name;

    public Customer(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String toString() {
        return name;
    }
}

class orderItem {
    String productname;
    String category;
    double price;
    int quantity;

    public orderItem(String productname, String category, double price, int quantity) {
        this.productname = productname;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    // Calculate item total
    public double getTotal() {
        return price * quantity;
    }
}

class order {
    int orderId;
    Customer customer;
    LocalDate orderDate;
    List<orderItem> items;

    public order(
            int orderId,
            Customer customer,
            LocalDate orderDate,
            List<orderItem> items) {

        this.orderId = orderId;
        this.customer = customer;
        this.orderDate = orderDate;
        this.items = items;
    }

    public double getTotal() {

        return items.stream()
                .mapToDouble(orderItem::getTotal)
                .sum();
    }
    // - items.stream() creates a stream of order items.
    // - mapToDouble() converts each item into its calculated total.
    // - OrderItem::getTotal calls the getTotal() method for each item.
    // - sum() adds all the values.

}

public class Main {
    public static void main(String[] args) {
        







        //Task1 : revenue per category
        Map<String, Double> revenuePerCategory =
            orders.stream()

                .flatMap(order -> order.items.stream())

                .collect(Collectors.groupingBy(
                    item -> item.category,

                    Collectors.summingDouble(
                        item -> item.getTotal()
                    )
                ));
        
        System.out.println("Revenue per category");
        revenuePerCategory.forEach((category,revenue)->
            System.out.println(category + " " + revenue)
        );

        // task2 : Top 2 customers 
        Map<Customer,Double> customer_spending = orders.stream()
            .collect(Collectors.groupingBy(
                order->order.customer,
                Collectors.summingDouble(
                        order -> order.getTotal()
                    )
            )
        );

        List<Map.Entry<Customer,Double>> topcustomers = 
            customer_spending.entrySet()
                .stream()
                .sorted(
                    Map.Entry.<Customer, Double>comparingByValue()
                        .reversed()
                )
                .limit(3)
                .collect(Collectors.toList());
        
        // 1. stream() – Creates a stream from the entries.
        // 2. sorted(...) – Sorts customers by spending in descending order.
        // 3. limit(3) – Keeps only the first 3 customers.
        // 4. collect(Collectors.toList()) – Converts those 3 stream elements into a List.
       
       
        System.out.println("\nTop Three Customer");
        topcustomers.forEach(entry ->
            System.out.println(
                entry.getKey().name + " : ₹" + entry.getValue()
            )
        );
;
        
        // Task3 monthly orders
        Map<YearMonth,Long> monthlyorders = 
                orders.stream()

                .collect(
                    Collectors.groupingBy(order -> YearMonth.from(order.orderDate),
                    Collectors.counting()
                )
                );
        
        
        
        
        


    }
}

/*
 * Java Streams is to process collections in a more declarative,readable and
 * composable way.
 * Collection processing pipeline
 * 
 * 
 * - For loop: Tell Java how to iterate and process.
 * - Stream: Describe what processing you want to perform
 * 
 * 
 * 2. filter()
 * Selects elements that satisfy a condition.
 * orders.stream()
 * .filter(order -> order.total > 1000);
 * 
 * Only orders with a total greater than ₹1,000 are selected
 * 
 * 3. flatMap()
 * Used when each element contains another collection and we want to combine all
 * nested elements into one stream.
 * 
 * Imagine:
 * Orders containing items
 * Order 1 → Laptop, Mouse
 * Order 2 → Keyboard, Monitor
 * flatMap()
 * 
 * Laptop, Mouse, Keyboard, Monitor
 * 
 * 
 * 4. groupingBy()
 * Groups elements based on a particular property.
 * Collectors.groupingBy(
 * item -> item.category
 * );
 * 
 * 
 * For example, it groups products into Electronics, Clothing, etc.
 * 5. summingDouble()
 * Calculates the sum of numeric values.
 * Collectors.summingDouble(
 * item -> item.price
 * );
 * 
 * 
 * 6. partitioningBy()
 * Divides elements into exactly two groups based on a condition: true and
 * false.
 * Collectors.partitioningBy(
 * order -> order.total > 1000
 * );
 * 
 * 
 * It returns a Map<Boolean, List<Order>>.
 * 
 * 
 */