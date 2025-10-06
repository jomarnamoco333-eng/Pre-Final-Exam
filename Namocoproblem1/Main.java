/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Namocoproblem1;

/**
 *
 * @author User
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("--- Testing Car ---");
        Car sedan = new Car(4, "Honda", "Civic");
        System.out.println(sedan);
        sedan.start_engine();
        sedan.start_engine();
        System.out.println(sedan);
        sedan.stop_engine();

        System.out.println("\n--- Testing Truck ---");
        Truck pickup = new Truck(5, "Ford", "F-150");
        System.out.println(pickup);
        pickup.start_engine();
        System.out.println(pickup);
        pickup.stop_engine();

        System.out.println("\n--- Testing Polymorphism ---");
        Vehicle vehicle1 = sedan;
        Vehicle vehicle2 = pickup;

        System.out.println(vehicle1.getBrand() + ": " + vehicle1.isEngineRunning());
        System.out.println(vehicle2.getBrand() + ": " + vehicle2.isEngineRunning());
    }
}


