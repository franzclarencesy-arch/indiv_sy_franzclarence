package com.joysistvi.s15.activity;

public class Pen {

    private String brand;
    private String color;
    private double weightInGrams;

    // Parameterized constructor
    public Pen(String brand, String color, double weightInGrams) {
        this.brand = brand;
        this.color = color;
        this.weightInGrams = weightInGrams;
    }

    // Getters and setters
    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getWeightInGrams() {
        return weightInGrams;
    }

    public void setWeightInGrams(double weightInGrams) {
        this.weightInGrams = weightInGrams;
    }

    // Basic write method
    public void write() {
        System.out.println("Writing with a pen.");
    }

    // Refill method
    public void refill() {
        System.out.println("Refilling the pen.");
    }

    // Prepare to write method
    public void prepareToWrite() {
        System.out.println("Preparing the pen to write.");
    }

    // Overloaded write method with one parameter
    public void write(String text) {
        System.out.println("Writing \"" + text + "\" with a pen.");
    }

    // Overloaded write method with two parameters
    public void write(String text, String inkColor) {
        System.out.println(
                "Writing \"" + text + "\" in " + inkColor + " ink with a pen."
        );
    }

    // Display shared information
    @Override
    public String toString() {
        return "Brand: " + brand + "\n"
                + "Color: " + color + "\n"
                + "Weight in Grams: " + weightInGrams;
    }
}