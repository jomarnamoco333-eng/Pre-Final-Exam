/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Namocoproblem1;

/**
 *
 * @author User
 */
public class Vehicle {
    
    protected String brand;
    protected String model;
    protected boolean isEngineRunning;
    protected boolean hasEngine;


    public Vehicle(String brand, String model, boolean hasEngine) {
        this.brand = brand;
        this.model = model;
        this.isEngineRunning = false;
        this.hasEngine = hasEngine;
    }


    public abstract void start_engine();

  
    public void stop_engine() {
        if (isEngineRunning) {
            isEngineRunning = false;
            System.out.println(brand + " " + model + "'s engine has been stopped.");
        } else {
            System.out.println(brand + " " + model + "'s engine is already off.");
        }
    }

 
    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public boolean isEngineRunning() {
        return isEngineRunning;
    }


    @Override
    public String toString() {
        return "Brand: " + brand + ", Model: " + model + ", Engine Running: " + isEngineRunning;
    }
}


