package com.innowise;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MetricsTest {

    private Customer customer1;
    private Customer customer2;
    private Customer customer3;
    private OrderItem item1;
    private OrderItem item2;
    private OrderItem item3;
    private Order order1;
    private Order order2;
    private Order order3;
    private Order order4;
    private Order order5;
    private Order order6;

    private static final double DELTA = 0.001;
    private static final double ORDER1_TOTAL = 2100.0;
    private static final double ORDER2_TOTAL = 90.0;
    private static final double ORDER4_TOTAL = 1000.0;
    private static final double ORDER6_TOTAL = 2000.0;
    private static final double EXPECTED_TOTAL_INCOME = ORDER1_TOTAL + ORDER2_TOTAL + ORDER4_TOTAL + ORDER6_TOTAL;
    private static final double EXPECTED_AVERAGE_CHECK = 1297.5;
    private static final double ZERO_INCOME = 0.0;

    @BeforeEach
    void setUp() {
        customer1 = new Customer("CUST001", "John Doe", "john@email.com",
                LocalDateTime.now().minusDays(10), 30, "New York");
        customer2 = new Customer("CUST002", "Alice Smith", "alice@email.com",
                LocalDateTime.now().minusDays(20), 25, "London");
        customer3 = new Customer("CUST003", "Bob Johnson", "bob@email.com",
                LocalDateTime.now().minusDays(5), 35, "Paris");

        item1 = new OrderItem("Laptop", 2, 1000.0, Category.ELECTRONICS);
        item2 = new OrderItem("Book", 5, 20.0, Category.BOOKS);
        item3 = new OrderItem("T-Shirt", 3, 30.0, Category.CLOTHING);
        OrderItem item4 = new OrderItem("Smartphone", 1, 800.0, Category.ELECTRONICS);
        OrderItem item5 = new OrderItem("Laptop", 1, 1000.0, Category.ELECTRONICS);

        order1 = new Order("ORD001", LocalDateTime.now().minusDays(5),
                customer1, Arrays.asList(item1, item2), OrderStatus.DELIVERED);

        order2 = new Order("ORD002", LocalDateTime.now().minusDays(3),
                customer2, Collections.singletonList(item3), OrderStatus.DELIVERED);

        order3 = new Order("ORD003", LocalDateTime.now().minusDays(2),
                customer1, List.of(item4), OrderStatus.PROCESSING);

        order4 = new Order("ORD004", LocalDateTime.now().minusDays(1),
                customer3, List.of(item5), OrderStatus.DELIVERED);

        order5 = new Order("ORD005", LocalDateTime.now(),
                customer1, Collections.singletonList(item2), OrderStatus.CANCELLED);

        order6 = new Order("ORD006", LocalDateTime.now(),
                customer2, Collections.singletonList(item1), OrderStatus.DELIVERED);
    }

    @Test
    void testGetUniqueCities() {
        // Given
        List<Order> orders = Arrays.asList(order1, order2, order3, order4);

        // When
        List<String> uniqueCities = Metrics.getUniqueCities(orders);

        // Then
        assertEquals(3, uniqueCities.size());
        assertTrue(uniqueCities.contains("New York"));
        assertTrue(uniqueCities.contains("London"));
        assertTrue(uniqueCities.contains("Paris"));
        assertFalse(uniqueCities.contains("Berlin"));
    }

    @Test
    void testGetUniqueCities_EmptyList() {
        // Given
        List<Order> emptyOrders = List.of();

        // When
        List<String> uniqueCities = Metrics.getUniqueCities(emptyOrders);

        // Then
        assertTrue(uniqueCities.isEmpty());
    }

    @Test
    void testGetUniqueCities_DuplicateCities() {
        // Given
        Customer sameCityCustomer = new Customer("CUST004", "Mike", "mike@email.com",
                LocalDateTime.now(), 28, "New York");
        Order order7 = new Order("ORD007", LocalDateTime.now(), sameCityCustomer,
                Collections.singletonList(item1), OrderStatus.NEW);
        List<Order> orders = Arrays.asList(order1, order7);

        // When
        List<String> uniqueCities = Metrics.getUniqueCities(orders);

        // Then
        assertEquals(1, uniqueCities.size());
        assertEquals("New York", uniqueCities.getFirst());
    }

    @Test
    void testGetTotalIncome() {
        // Given
        List<Order> orders = Arrays.asList(order1, order2, order4, order6);

        // When
        double totalIncome = Metrics.getTotalIncome(orders);

        // Then
        assertEquals(EXPECTED_TOTAL_INCOME, totalIncome, DELTA);
    }

    @Test
    void testGetTotalIncome_NoDeliveredOrders() {
        // Given
        Order processingOrder = new Order("ORD007", LocalDateTime.now(),
                customer1, Collections.singletonList(item1), OrderStatus.PROCESSING);
        Order cancelledOrder = new Order("ORD008", LocalDateTime.now(),
                customer2, Collections.singletonList(item2), OrderStatus.CANCELLED);
        List<Order> orders = Arrays.asList(processingOrder, cancelledOrder);

        // When
        double totalIncome = Metrics.getTotalIncome(orders);

        // Then
        assertEquals(ZERO_INCOME, totalIncome, DELTA);
    }

    @Test
    void testGetTotalIncome_EmptyOrderItems() {
        // Given
        Order emptyOrder = new Order("ORD009", LocalDateTime.now(),
                customer1, List.of(), OrderStatus.DELIVERED);
        List<Order> orders = Arrays.asList(emptyOrder, order1);

        // When
        double totalIncome = Metrics.getTotalIncome(orders);

        // Then
        assertEquals(ORDER1_TOTAL, totalIncome, DELTA);
    }

    @Test
    void testGetMostPopularProducts() {
        // Given
        List<Order> orders = Arrays.asList(order1, order4, order6);

        // When
        String mostPopular = Metrics.getMostPopularProducts(orders);

        // Then
        assertTrue("Laptop".equals(mostPopular) || "Book".equals(mostPopular));
    }

    @Test
    void testGetMostPopularProducts_SingleProduct() {
        // Given
        List<Order> orders = Collections.singletonList(order2);

        // When
        String mostPopular = Metrics.getMostPopularProducts(orders);

        // Then
        assertEquals("T-Shirt", mostPopular);
    }

    @Test
    void testGetMostPopularProducts_NoDeliveredOrders() {
        // Given
        Order processingOrder = new Order("ORD007", LocalDateTime.now(),
                customer1, Collections.singletonList(item1), OrderStatus.PROCESSING);
        List<Order> orders = List.of(processingOrder);

        // When
        String mostPopular = Metrics.getMostPopularProducts(orders);

        // Then
        assertEquals("No such product found", mostPopular);
    }

    @Test
    void testGetAverageCheckForDeliveredOrders() {
        // Given
        List<Order> orders = Arrays.asList(order1, order2, order4, order6);

        // When
        double averageCheck = Metrics.getAverageCheckForDeliveredOrders(orders);

        // Then
        assertEquals(EXPECTED_AVERAGE_CHECK, averageCheck, DELTA);
    }

    @Test
    void testGetAverageCheckForDeliveredOrders_SingleOrder() {
        // Given
        List<Order> orders = Collections.singletonList(order1);

        // When
        double averageCheck = Metrics.getAverageCheckForDeliveredOrders(orders);

        // Then
        assertEquals(ORDER1_TOTAL, averageCheck, DELTA);
    }

    @Test
    void testGetAverageCheckForDeliveredOrders_NoDeliveredOrders() {
        // Given
        List<Order> orders = Arrays.asList(order3, order5);

        // When
        double averageCheck = Metrics.getAverageCheckForDeliveredOrders(orders);

        // Then
        assertEquals(ZERO_INCOME, averageCheck, DELTA);
    }

    @Test
    void testGetCustomersWithMoreThen5Orders() {
        // Given
        Order order7 = new Order("ORD007", LocalDateTime.now(), customer1,
                Collections.singletonList(item1), OrderStatus.DELIVERED);
        Order order8 = new Order("ORD008", LocalDateTime.now(), customer1,
                Collections.singletonList(item2), OrderStatus.DELIVERED);
        Order order9 = new Order("ORD009", LocalDateTime.now(), customer1,
                Collections.singletonList(item3), OrderStatus.DELIVERED);
        Order order10 = new Order("ORD010", LocalDateTime.now(), customer3,
                Collections.singletonList(item1), OrderStatus.DELIVERED);
        Order order11 = new Order("ORD011", LocalDateTime.now(), customer3,
                Collections.singletonList(item2), OrderStatus.DELIVERED);
        Order order12 = new Order("ORD012", LocalDateTime.now(), customer3,
                Collections.singletonList(item3), OrderStatus.DELIVERED);

        List<Order> orders = Arrays.asList(order1, order2, order3, order4, order5, order6,
                order7, order8, order9, order10, order11, order12);

        // When
        Set<String> customerIds = Metrics.getCustomersWithMoreThen5Orders(orders);

        // Then
        assertEquals(1, customerIds.size());
        assertTrue(customerIds.contains("CUST001"));
        assertFalse(customerIds.contains("CUST003"));
        assertFalse(customerIds.contains("CUST002"));
    }

    @Test
    void testGetCustomersWith5Orders_NoCustomersWithMoreThen5Orders() {
        // Given
        List<Order> orders = Arrays.asList(order1, order2, order3);

        // When
        Set<String> customerIds = Metrics.getCustomersWithMoreThen5Orders(orders);

        // Then
        assertTrue(customerIds.isEmpty());
    }

    @Test
    void testGetCustomersWithMoreThen5Orders_EmptyList() {
        // Given
        List<Order> emptyOrders = List.of();

        // When
        Set<String> customerIds = Metrics.getCustomersWithMoreThen5Orders(emptyOrders);

        // Then
        assertTrue(customerIds.isEmpty());
    }

    @Test
    void testGetCustomersWith5Orders_ExactlyMoreThen5Orders() {
        // Given
        Customer customerWith5Orders = new Customer("CUST005", "Test", "test@email.com",
                LocalDateTime.now(), 30, "Berlin");
        Order order7 = new Order("ORD007", LocalDateTime.now(), customerWith5Orders,
                Collections.singletonList(item1), OrderStatus.NEW);
        Order order8 = new Order("ORD008", LocalDateTime.now(), customerWith5Orders,
                Collections.singletonList(item2), OrderStatus.NEW);
        Order order9 = new Order("ORD009", LocalDateTime.now(), customerWith5Orders,
                Collections.singletonList(item3), OrderStatus.NEW);
        List<Order> orders = Arrays.asList(order1, order7, order8, order9);

        // When
        Set<String> customerIds = Metrics.getCustomersWithMoreThen5Orders(orders);

        // Then
        assertTrue(customerIds.isEmpty());
    }
}