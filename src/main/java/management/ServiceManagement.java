package management;

import dto.DatabaseManager;
import model.Service;

import java.util.List;

public class ServiceManagement extends DatabaseManager<Service>{
    private List<Service> listServices;

    public ServiceManagement() {
        super("src/database/services.csv");
        this.listServices = readFile();
    }

    private boolean isExistName(String name) {
        for (Service s : listServices) {
            if (s.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean add(Service s) {
        if (!isExistName(s.getName())) {
            listServices.add(s);
            writeFile(listServices);
            return true;
        }
        return false;
    }

    @Override
    public boolean update(Long id, Service s) {
        int index = findIndexById(id);
        if (isExistName(s.getName())) {
            listServices.set(index, s);
            writeFile(listServices);
            return true;
        }
        return false;
    }

    @Override
    public boolean delete(Long id) {
        int index = findIndexById(id);
        if (index != -1) {
            listServices.remove(index);
            writeFile(listServices);
            return true;
        }
        return false;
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
}
