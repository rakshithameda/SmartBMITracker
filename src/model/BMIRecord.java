package model;

import java.time.LocalDate;

public class BMIRecord {
    private double weight;
    private double height;
    private double bmi;
    private String status;
    private LocalDate date;

    public BMIRecord(double weight, double height, double bmi, String status, LocalDate date) {
        this.weight = weight;
        this.height = height;
        this.bmi = bmi;
        this.status = status;
        this.date = date;
    }

    public double getWeight() { return weight; }
    public double getHeight() { return height; }
    public double getBmi() { return bmi; }
    public String getStatus() { return status; }
    public LocalDate getDate() { return date; }

    @Override
    public String toString() {
        return date + " - Weight: " + weight + "kg, Height: " + height + "m, BMI: " + bmi + ", Status: " + status;
    }
}