package model;

import java.util.Date;

public class Service {
    private Long id;
    private String name;
    private double price;

    public Service() {
    }

    public Service(String name, double price) {
        this.id = Math.round(Math.random() * new Date().getTime());
        this.name = name;
        this.price = price;
    }

    public Service(Long id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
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

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "name: '" + name + " | price: " + price;
    }
}
