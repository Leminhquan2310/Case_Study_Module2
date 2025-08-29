package controller;

import model.Order;
import service.OrderService;

import java.time.LocalDate;
import java.util.List;

public class OrderController {
    private final OrderService orderService = new OrderService();

    public void addOrder(Order order) {
        orderService.addOrder(order);
    }

    public double getRevenueByDate(LocalDate from, LocalDate to) {
        return orderService.getRevenueByDate(from, to);
    }

    public double getTotalRevenue() {
        return orderService.getTotalRevenue();
    }

    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    public Order getOrderById(Long id) {
        return orderService.getOrderById(id);
    }
}
