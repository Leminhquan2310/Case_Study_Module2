package repository;

import dto.DatabaseManager;
import model.Order;

import java.time.LocalDate;
import java.util.List;

public class OrderRepository extends DatabaseManager<Order> {
    private List<Order> listOrders;

    public OrderRepository() {
        super("src/main/resources/database/orders.csv");
        listOrders = readFile();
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
    public void add(Order order) {
        listOrders.add(order);
        writeFile(listOrders);
    }

    @Override
    public Order update(Long id, Order order) {
        int index = findIndexById(id);
        Order o = listOrders.set(index, order);
        writeFile(listOrders);
        return o;
    }

    @Override
    public void delete(Long id) {
        int index = findIndexById(id);
        listOrders.remove(index);
        writeFile(listOrders);
    }

    @Override
    public List<Order> getAll() {
        return listOrders;
    }

    @Override
    public Order findOne(Long id) {
        for (Order o : listOrders) {
            if (o.getId().equals(id)) return o;
        }
        return null;
    }

    @Override
    public int findIndexById(Long id) {
        for (int i = 0; i < listOrders.size(); i++) {
            if (listOrders.get(i).getId().equals(id)) return i;
        }
        return -1;
    }
}
