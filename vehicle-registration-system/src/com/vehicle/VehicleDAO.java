package com.vehicle;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehicleDAO {

    public VehicleDAO() {
        createTable();
    }

    private void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS vehicles (" +
                     "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                     "registration_number TEXT UNIQUE NOT NULL," +
                     "owner_name TEXT NOT NULL," +
                     "vehicle_type TEXT," +
                     "model TEXT)";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addVehicle(Vehicle vehicle) {
        String sql = "INSERT INTO vehicles (registration_number, owner_name, vehicle_type, model) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, vehicle.getRegistrationNumber());
            pstmt.setString(2, vehicle.getOwnerName());
            pstmt.setString(3, vehicle.getVehicleType());
            pstmt.setString(4, vehicle.getModel());
            
            pstmt.executeUpdate();
            System.out.println("Vehicle added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Vehicle> getAllVehicles() {
        List<Vehicle> list = new ArrayList<>();
        String sql = "SELECT * FROM vehicles";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                list.add(new Vehicle(
                    rs.getInt("id"),
                    rs.getString("registration_number"),
                    rs.getString("owner_name"),
                    rs.getString("vehicle_type"),
                    rs.getString("model")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void updateVehicle(Vehicle vehicle) {
        String sql = "UPDATE vehicles SET registration_number=?, owner_name=?, vehicle_type=?, model=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, vehicle.getRegistrationNumber());
            pstmt.setString(2, vehicle.getOwnerName());
            pstmt.setString(3, vehicle.getVehicleType());
            pstmt.setString(4, vehicle.getModel());
            pstmt.setInt(5, vehicle.getId());
            
            pstmt.executeUpdate();
            System.out.println("Vehicle updated successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteVehicle(int id) {
        String sql = "DELETE FROM vehicles WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("Vehicle deleted successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
