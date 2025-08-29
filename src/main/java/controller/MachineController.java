package controller;


import model.Machine;
import service.MachineService;

import java.util.List;

public class MachineController  {
    private final MachineService machineService = new MachineService();

    public void updatePriceEachHour(double newPrice) {
        machineService.updatePriceEachHour(newPrice);
    }

    public boolean isExistName(String name) {
        return machineService.isExistName(name);
    }

    public void resetMachine(Long id) {
        machineService.resetMachine(id);
    }

    public double getBill(Long id) {
        return machineService.getBill(id);
    }

    public boolean turnOn(Long id) {
        return machineService.turnOn(id);
    }

    public double getPriceEachHour() {
        return machineService.getPriceEachHour();
    }

    public List<Machine> getMachinesByStatus(String status) {
        return machineService.getMachinesByStatus(status);
    }

    public List<Machine> getAllMachines() {
        return machineService.getAllMachines();
    }

    public boolean addMachine(Machine machine) {
        return machineService.addMachine(machine);
    }

    public boolean updateMachine(Long id, Machine machine) {
        return machineService.updateMachine(id, machine);
    }

    public boolean deleteMachine(Long id) {
        return machineService.deleteMachine(id);
    }

    public Machine findOneByIndex(int index) {
        return machineService.findOneByIndex(index);
    }


}
