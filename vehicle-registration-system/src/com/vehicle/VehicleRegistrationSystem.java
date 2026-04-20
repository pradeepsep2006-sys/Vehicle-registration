package com.vehicle;

import java.util.Scanner;
import java.util.List;

public class VehicleRegistrationSystem {
    private VehicleDAO vehicleDAO = new VehicleDAO();
    private Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\n--- Vehicle Registration System ---");
            System.out.println("1. Add Vehicle");
            System.out.println("2. View All Vehicles");
            System.out.println("3. Update Vehicle");
            System.out.println("4. Delete Vehicle");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1: addVehicle(); break;
                case 2: viewVehicles(); break;
                case 3: updateVehicle(); break;
                case 4: deleteVehicle(); break;
                case 5: System.out.println("Exiting..."); return;
                default: System.out.println("Invalid option!");
            }
        }
    }

    private void addVehicle() {
        System.out.print("Registration Number: ");
        String reg = scanner.nextLine();
        System.out.print("Owner Name: ");
        String owner = scanner.nextLine();
        System.out.print("Vehicle Type: ");
        String type = scanner.nextLine();
        System.out.print("Model: ");
        String model = scanner.nextLine();

        vehicleDAO.addVehicle(new Vehicle(reg, owner, type, model));
    }

    private void viewVehicles() {
        List<Vehicle> vehicles = vehicleDAO.getAllVehicles();
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles found.");
        } else {
            for (Vehicle v : vehicles) {
                System.out.println(v);
            }
        }
    }

    private void updateVehicle() {
        System.out.print("Enter ID of vehicle to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("New Registration Number: ");
        String reg = scanner.nextLine();
        System.out.print("New Owner Name: ");
        String owner = scanner.nextLine();
        System.out.print("New Vehicle Type: ");
        String type = scanner.nextLine();
        System.out.print("New Model: ");
        String model = scanner.nextLine();

        vehicleDAO.updateVehicle(new Vehicle(id, reg, owner, type, model));
    }

    private void deleteVehicle() {
        System.out.print("Enter ID of vehicle to delete: ");
        int id = scanner.nextInt();
        vehicleDAO.deleteVehicle(id);
    }
}
