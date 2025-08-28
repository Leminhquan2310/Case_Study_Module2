package model;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Order {
    private Long id;
    private Long machineId;
    private double totalAmount;
    private LocalDate createdAt;

    public Order() {
    }

    public Order(Long id, Long machineId, double totalAmount, LocalDate createdAt) {
        this.id = id;
        this.machineId = machineId;
        this.totalAmount = totalAmount;
        this.createdAt = createdAt;
    }

    public Order(Long machineId, double totalAmount, LocalDate createdAt) {
        this.id = Math.round(Math.random() * new Date().getTime());
        this.machineId = machineId;
        this.totalAmount = totalAmount;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMachineId() {
        return machineId;
    }

    public void setMachineId(Long machineId) {
        this.machineId = machineId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }


}
