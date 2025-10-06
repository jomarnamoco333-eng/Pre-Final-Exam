/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Namocoproblem1;

/**
 *
 * @author User
 */
public class Truck extends Vehicle {

    private int max_load;

    public Truck(int max_load, String brand, String model) {

        super(brand, model, true);
        this.max_load = max_load;
    }

    @Override
    public void start_engine() {
        if (!hasEngine) {
            System.err.println("Error: Cannot start " + getBrand() + " " + getModel() + ". It does not have an engine.");
            return;
        }

        if (!isEngineRunning) {
            isEngineRunning = true;
            System.out.println("The " + getBrand() + " " + getModel() + " (Truck) is starting its powerful engine with a loud rumble.");
        } else {
            System.out.println("The truck's engine is already running.");
        }
    }

    
    public int getMax_load() {
        return max_load;
    }

    public void setMax_load(int max_load) {
        this.max_load = max_load;
    }

    // Override toString to include max_load
    @Override
    public String toString() {
        return "Truck [" + super.toString() + ", Max Load: " + max_load + " tons]";
    }
}
