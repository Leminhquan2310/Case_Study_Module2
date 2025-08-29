package service;

import config.MachineConfig;
import model.Machine;
import repository.MachineRepository;

import java.time.LocalDateTime;
import java.util.List;

public class MachineService {
    private final MachineRepository machineRepository = new MachineRepository();

    public double getPriceEachHour() {
        return MachineConfig.getPriceEachHour();
    }

    public void updatePriceEachHour(double newPrice) {
        MachineConfig.setPriceEachHour(newPrice);
    }

    public boolean isExistName(String name) {
        return machineRepository.getAll().stream()
                .anyMatch(m -> m.getName().equals(name));
    }

    public void resetMachine(Long id) {
        Machine machine = machineRepository.findOne(id);
        if (machine == null) throw new NullPointerException();
        machine.setStatus("Disable");
        machine.setTimeStart(null);
        machine.setServices(0);
        machineRepository.update(id, machine);
    }

    public double getBill(Long id) {
        Machine machine = machineRepository.findOne(id);
        if (machine == null) return 0;
        return (double) machine.getUsageTime() / 60 * MachineConfig.getPriceEachHour() + machine.getServices();
    }

    public boolean turnOn(Long id) {
        Machine machine = machineRepository.findOne(id);
        if (machine == null || "Available".equals(machine.getStatus())) return false;
        machine.setStatus("Available");
        machine.setTimeStart(LocalDateTime.now());
        machineRepository.update(id, machine);
        return true;
    }

    public List<Machine> getMachinesByStatus(String status) {
        return machineRepository.getMachinesByStatus(status);
    }

    public List<Machine> getAllMachines() {
        return machineRepository.getAll();
    }

    public Machine getMachine(Long id) {
        return machineRepository.findOne(id);
    }

    public boolean addMachine(Machine machine) {
        if (machine == null) return false;
        machineRepository.add(machine);
        return true;
    }

    public boolean updateMachine(Long id, Machine machine) {
        if (machineRepository.findOne(id) == null) return false;
        machineRepository.update(id, machine);
        return true;
    }

    public boolean deleteMachine(Long id) {
        if (machineRepository.findOne(id) == null) return false;
        machineRepository.delete(id);
        return true;
    }

    public Machine findOneByIndex(int index) {
        return machineRepository.findOneByIndex(index);
    }

}
