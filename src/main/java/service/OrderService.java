package service;

import model.Order;
import repository.OrderRepository;

import java.time.LocalDate;
import java.util.List;

public class OrderService {
    private final OrderRepository orderRepository = new OrderRepository();

    public void addOrder(Order order) {
        if (order == null) throw new IllegalArgumentException("Order cannot be null");
        orderRepository.add(order);
    }

    public double getRevenueByDate(LocalDate from, LocalDate to) {
        double sumRevenue = 0;
        for (Order o : orderRepository.getAll()) {
            int cpFrom = o.getCreatedAt().compareTo(from);
            int cpTo = o.getCreatedAt().compareTo(to);
            if (cpFrom >= 0 && cpTo <= 0) {
                sumRevenue += o.getTotalAmount();
            }
        }
        return sumRevenue;
    }

    public double getTotalRevenue() {
        return orderRepository.getAll()
                .stream()
                .mapToDouble(Order::getTotalAmount)
                .sum();
    }

    public List<Order> getAllOrders() {
        return orderRepository.getAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findOne(id);
    }
}
