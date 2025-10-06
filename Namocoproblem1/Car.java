/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Namocoproblem1;

/**
 *
 * @author User
 */
public class Car extends Vehicle{ 
    private int num_doors;

    // Constructor
    public Car(int num_doors, String brand, String model) {
        super(brand, model, true);
        this.num_doors = num_doors;
    }

   
    @Override
    public void start_engine() {
        if (!hasEngine) {
            System.err.println("Error: Cannot start " + getBrand() + " " + getModel() + ". It does not have an engine.");
            return;
        }

        if (!isEngineRunning) {
            isEngineRunning = true;
            System.out.println("The " + getBrand() + " " + getModel() + " (Car) is starting its engine quietly.");
        } else {
            System.out.println("The car's engine is already running.");
        }
    }

    // Getter and Setter for num_doors
    public int getNum_doors() {
        return num_doors;
    }

    public void setNum_doors(int num_doors) {
        this.num_doors = num_doors;
    }

    // Override toString to include num_doors
    @Override
    public String toString() {
        return "Car [" + super.toString() + ", Number of Doors: " + num_doors + "]";
    }
}
