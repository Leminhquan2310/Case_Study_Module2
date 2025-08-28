package model;

import util.ColorChar;

import java.io.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;

public class Machine {
    private Long id;
    private String name;
    private String status;
    private LocalDateTime timeStart;
    private double services;
    public static double priceEachHour;

    static {
        File file = new File("src/database/data_unique.csv");
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String priceStr = br.readLine();
            setPriceEachHour(Double.parseDouble(priceStr));
        } catch (IOException e) {
            System.out.println("Lỗi");
        }
    }

    public Machine(Long id, String name, String status, LocalDateTime timeStart, double services) {
        this.id = id;
        this.name = name;
        this.status = status;
        this.timeStart = timeStart;
        this.services = services;
    }

    public Machine(String name) {
        this.id = Math.round(Math.random() * new Date().getTime());
        this.name = name;
        this.status = "Disable";
        this.timeStart = null;
        this.services = 0;
    }

    public int getUsageTime() {
        Duration duration = Duration.between(this.getTimeStart(), LocalDateTime.now());
        return (int) duration.toMinutes();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getTimeStart() {
        return timeStart;
    }

    public void setTimeStart(LocalDateTime timeStart) {
        this.timeStart = timeStart;
    }

    public double getServices() {
        return services;
    }

    public void setServices(double services) {
        this.services = services;
    }


    public static double getPriceEachHour() {
        return priceEachHour;
    }

    public static void setPriceEachHour(double priceEachHour) {
        Machine.priceEachHour = priceEachHour;
        try {
            File file = new File("src/database/data_unique.csv");
            BufferedWriter bw = new BufferedWriter(new FileWriter(file));
            bw.write(priceEachHour + "");
            bw.close();
        } catch (IOException e) {
            System.err.println("Lỗi ghi file");
        }
    }

    @Override
    public String toString() {
        String statusDisplay = status.equals("Available") ? ColorChar.getGreen("Online") : ColorChar.getRed("Offline");
        return "name: " + name + " | status: " + statusDisplay;
    }
}
