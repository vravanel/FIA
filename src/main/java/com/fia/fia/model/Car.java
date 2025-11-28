package com.fia.fia.model;

import jakarta.persistence.*;

@Entity
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private double speedKmH;

    public Car() {
    }

    public Car(String name, double speedKmH) {
        this.name = name;
        this.speedKmH = speedKmH;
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

    public double getSpeedKmH() {
        return speedKmH;
    }

    public void setSpeedKmH(double speedKmH) {
        this.speedKmH = speedKmH;
    }
}
