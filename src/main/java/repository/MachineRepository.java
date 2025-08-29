package repository;

import dto.DatabaseManager;
import model.Machine;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MachineRepository extends DatabaseManager<Machine> {
    private List<Machine> listMachines;

    public MachineRepository() {
        super("src/main/resources/database/machines.csv");
        this.listMachines = readFile();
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
    public void add(Machine machine) {
        listMachines.add(machine);
        writeFile(listMachines);
    }

    @Override
    public Machine update(Long id, Machine machine) {
        int index = findIndexById(id);
        Machine m = listMachines.set(index, machine);
        writeFile(listMachines);
        return m;
    }

    @Override
    public void delete(Long id) {
        int index = findIndexById(id);
        listMachines.remove(index);
        writeFile(listMachines);
    }

    @Override
    public List<Machine> getAll() {
        return listMachines;
    }

    @Override
    public Machine findOne(Long id) {
        for (Machine m : listMachines) {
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


    public Machine findOneByIndex(int index) {
        return listMachines.get(index);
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
}
