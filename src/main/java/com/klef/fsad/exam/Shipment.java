package com.klef.fsad.exam;

import javax.persistence.*;

@Entity
@Table(name="shipment")
public class Shipment {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String date;
    private String status;
    private String destination;
    private double weight;

    public Shipment() {}

    public Shipment(String name, String date, String status, String destination, double weight)
    {
        this.name = name;
        this.date = date;
        this.status = status;
        this.destination = destination;
        this.weight = weight;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public String getDestination() {
        return destination;
    }

    public double getWeight() {
        return weight;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }
}
