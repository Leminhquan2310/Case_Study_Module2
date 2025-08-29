package repository;

import dto.DatabaseManager;
import model.Service;

import java.util.List;

public class ServiceRepository extends DatabaseManager<Service> {
    private List<Service> listServices;

    public ServiceRepository() {
        super("src/main/resources/database/services.csv");
        this.listServices = readFile();
    }

    @Override
    public void add(Service s) {
        listServices.add(s);
        writeFile(listServices);
    }

    @Override
    public Service update(Long id, Service s) {
        int index = findIndexById(id);
        Service service = listServices.set(index, s);
        writeFile(listServices);
        return service;
    }

    @Override
    public void delete(Long id) {
        int index = findIndexById(id);
        listServices.remove(index);
        writeFile(listServices);
    }

    @Override
    public List<Service> getAll() {
        return listServices;
    }

    @Override
    public Service findOne(Long id) {
        for (Service s : listServices) {
            if (s.getId().equals(id)) return s;
        }
        return null;
    }

    @Override
    public int findIndexById(Long id) {
        for (int i = 0; i < listServices.size(); i++) {
            Service s = listServices.get(i);
            if (s.getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public Service getDataFromLine(String line) {
        String[] doc = line.split(",");
        Long id = Long.valueOf(doc[0]);
        double price = Double.parseDouble(doc[2]);
        return new Service(id, doc[1], price);
    }

    @Override
    public String getStringFromData(Service s) {
        return s.getId() + "," + s.getName() + "," + s.getPrice();
    }

    public boolean isExistName(String name) {
        for (Service s : listServices) {
            if (s.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }
}
