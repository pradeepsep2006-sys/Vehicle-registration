package com.vehicle;

import com.google.gson.Gson;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.*;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.util.List;

public class Main {
    private static VehicleDAO vehicleDAO = new VehicleDAO();
    private static Gson gson = new Gson();

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        
        // API Endpoints
        server.createContext("/api/vehicles", new VehicleHandler());
        
        // Static File Server (Frontend)
        server.createContext("/", new StaticFileHandler());
        
        server.setExecutor(null);
        System.out.println("Website started at: http://localhost:8080");
        server.start();
    }

    static class VehicleHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String method = exchange.getRequestMethod();
            
            if ("GET".equalsIgnoreCase(method)) {
                List<Vehicle> vehicles = vehicleDAO.getAllVehicles();
                String json = gson.toJson(vehicles);
                sendResponse(exchange, json, 200, "application/json");
            } 
            else if ("POST".equalsIgnoreCase(method)) {
                InputStreamReader isr = new InputStreamReader(exchange.getRequestBody(), "utf-8");
                Vehicle vehicle = gson.fromJson(isr, Vehicle.class);
                try {
                    vehicleDAO.addVehicle(vehicle);
                    sendResponse(exchange, "{\"status\":\"success\"}", 200, "application/json");
                } catch (Exception e) {
                    sendResponse(exchange, "{\"error\":\"" + e.getMessage() + "\"}", 500, "application/json");
                }
            }
            else if ("DELETE".equalsIgnoreCase(method)) {
                String query = exchange.getRequestURI().getQuery();
                if (query != null && query.startsWith("id=")) {
                    int id = Integer.parseInt(query.substring(3));
                    try {
                        vehicleDAO.deleteVehicle(id);
                        sendResponse(exchange, "{\"status\":\"deleted\"}", 200, "application/json");
                    } catch (Exception e) {
                        sendResponse(exchange, "{\"error\":\"" + e.getMessage() + "\"}", 500, "application/json");
                    }
                }
            }
        }
    }

    static class StaticFileHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            if (path.equals("/")) path = "/index.html";
            
            File file = new File("vehicle-web-system/web" + path);
            if (file.exists()) {
                String contentType = Files.probeContentType(file.toPath());
                byte[] bytes = Files.readAllBytes(file.toPath());
                sendResponse(exchange, bytes, 200, contentType);
            } else {
                sendResponse(exchange, "404 Not Found", 404, "text/plain");
            }
        }
    }

    private static void sendResponse(HttpExchange exchange, Object data, int statusCode, String contentType) throws IOException {
        byte[] response;
        if (data instanceof byte[]) {
            response = (byte[]) data;
        } else {
            response = data.toString().getBytes();
        }
        
        exchange.getResponseHeaders().set("Content-Type", contentType);
        exchange.sendResponseHeaders(statusCode, response.length);
        OutputStream os = exchange.getResponseBody();
        os.write(response);
        os.close();
    }
}
