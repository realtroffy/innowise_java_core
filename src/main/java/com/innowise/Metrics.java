package com.innowise;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Metrics {

    public static List<String> getUniqueCities(List<Order> orders) {
        return orders.stream()
                .map(order -> order.getCustomer().getCity())
                .distinct()
                .toList();
    }

    public static double getTotalIncome(List<Order> orders) {
        return orders.stream().filter(order -> order.getStatus()==OrderStatus.DELIVERED)
                .flatMap(order ->order.getItems().stream())
                .map(orderItem -> orderItem.getQuantity()*orderItem.getPrice())
                .reduce(0.0, Double::sum);
    }

    public static String getMostPopularProducts(List<Order> orders) {
        return orders.stream().filter(order -> order.getStatus()==OrderStatus.DELIVERED)
                .flatMap(order -> order.getItems().stream())
                .collect(Collectors.groupingBy(OrderItem::getProductName, Collectors.summingInt(OrderItem::getQuantity)))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("No such product found");
    }

    public static double getAverageCheckForDeliveredOrders(List<Order> orders) {
        return orders.stream()
                .filter(order -> order.getStatus() == OrderStatus.DELIVERED)
                .mapToDouble(order -> order.getItems().stream()
                        .mapToDouble(item -> item.getQuantity() * item.getPrice())
                        .sum())
                .average()
                .orElse(0.0);
    }

    public static Set<String> getCustomersWithMoreThen5Orders(List<Order> orders) {
        return orders.stream()
                .map(Order::getCustomer)
                .collect(Collectors.groupingBy(Customer::getCustomerId, Collectors.counting()))
                .entrySet().stream()
                .filter(entry -> entry.getValue()>5)
                .map(Map.Entry::getKey)
                .collect(Collectors.toSet());
    }
}