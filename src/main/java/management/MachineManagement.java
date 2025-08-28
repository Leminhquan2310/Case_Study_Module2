package management;

import dto.DatabaseManager;
import model.Machine;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class MachineManagement extends DatabaseManager<Machine> {
    List<Machine> listMachines;

    public MachineManagement() {
        super("src/database/machines.csv");
        listMachines = readFile();
    }

    public void updatePriceEachHour(double newPrice) {
        Machine.setPriceEachHour(newPrice);
    }

    public Machine findOneByIndex(int index) {
        return listMachines.get(index);
    }

    public boolean isExistName(String name) {
        for (Machine s : listMachines) {
            if (s.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    public void resetMachine(Long id) {
        Machine machine = findOne(id);
        if (machine == null) throw new NullPointerException();
        machine.setStatus("Disable");
        machine.setTimeStart(null);
        machine.setServices(0);
         writeFile(listMachines);
    }

    public double getBill(Long id) {
        Machine machine = findOne(id);
        return (double) machine.getUsageTime() / 60 * Machine.getPriceEachHour() + machine.getServices();
    }

    public boolean turnOn(Long id) {
        int index = findIndexById(id);
        Machine machine = listMachines.get(index);
        if (machine.getStatus().equals("Available")) return false;
        machine.setStatus("Available");
        machine.setTimeStart(LocalDateTime.now());
        listMachines.set(index, machine);
        writeFile(listMachines);
        return true;
    }

    public List<Machine> getMachinesByStatus(String status) {
        List<Machine> list = new ArrayList<>();
        for (Machine m : listMachines) {
            if (m.getStatus().equals(status)) {
                list.add(m);
            }
        }
        return list;
    }

    @Override
    public Machine getDataFromLine(String line) {
        String[] doc = line.split(",");
        Long id = Long.valueOf(doc[0]);
        LocalDateTime timeStart;
        if (doc[3].equals("null")) timeStart = null;
        else {
            timeStart = LocalDateTime.parse(doc[3]);
        }
        double services = Double.parseDouble(doc[4]);
        return new Machine(id, doc[1], doc[2], timeStart, services);
    }

    @Override
    public String getStringFromData(Machine m) {
        return m.getId() + "," + m.getName() + "," + m.getStatus() + "," + m.getTimeStart() + "," + m.getServices();
    }

    @Override
    public boolean add(Machine machine) {
        listMachines.add(machine);
        writeFile(listMachines);
        return true;
    }

    @Override
    public boolean update(Long id, Machine machine) {
        int index = findIndexById(id);
        listMachines.set(index, machine);
        writeFile(listMachines);
        return true;
    }

    @Override
    public boolean delete(Long id) {
        int index = findIndexById(id);
        listMachines.remove(index);
        writeFile(listMachines);
        return false;
    }

    @Override
    public List<Machine> getAll() {
        return listMachines;
    }

    @Override
    public Machine findOne(Long id) {
        for (Machine m : listMachines){
            if (m.getId().equals(id)) return m;
        }
        return null;
    }

    @Override
    public int findIndexById(Long id) {
        for (int i = 0; i < listMachines.size(); i++) {
            Machine m = listMachines.get(i);
            if (m.getId().equals(id)) return i;
        }
        return -1;
    }
}
