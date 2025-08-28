package management;

import dto.DatabaseManager;
import model.Order;

import java.time.LocalDate;
import java.util.List;

public class OrderManagement extends DatabaseManager<Order> {
    List<Order> listOrders;

    public OrderManagement() {
        super("src/database/orders.csv");
        listOrders = readFile();
    }

    public double getRevenueByDate(LocalDate from, LocalDate to) {
        double sumRevenue = 0;
        for (Order o : listOrders) {
            int cpFrom = o.getCreatedAt().compareTo(from);
            int cpTo = o.getCreatedAt().compareTo(to);
            if (cpFrom >= 0 && cpTo <= 0) {
                sumRevenue += o.getTotalAmount();
            }
        }
        return sumRevenue;
    }

    public double getTotalRevenue() {
        return listOrders.stream().mapToDouble(Order::getTotalAmount).sum();
    }

    @Override
    public Order getDataFromLine(String line) {
        String[] doc = line.split(",");
        Long id = Long.valueOf(doc[0]);
        Long machineId = Long.valueOf(doc[1]);
        double totalAmount = Double.parseDouble(doc[2]);
        LocalDate createdAt = LocalDate.parse(doc[3]);
        return new Order(id, machineId, totalAmount, createdAt);
    }

    @Override
    public String getStringFromData(Order o) {
        return o.getId() + "," + o.getMachineId() + "," + o.getTotalAmount() + "," + o.getCreatedAt();
    }

    @Override
    public boolean add(Order order) {
        if (order == null) return false;
        listOrders.add(order);
        writeFile(listOrders);
        return true;
    }

    @Override
    public boolean update(Long id, Order order) {
        return false;
    }

    @Override
    public boolean delete(Long id) {
        return false;
    }

    @Override
    public List<Order> getAll() {
        return List.of();
    }

    @Override
    public Order findOne(Long id) {
        return null;
    }

    @Override
    public int findIndexById(Long id) {
        return 0;
    }
}
