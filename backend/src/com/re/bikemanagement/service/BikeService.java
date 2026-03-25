package com.re.bikemanagement.service;

import com.re.bikemanagement.model.*;
import com.re.bikemanagement.exception.*;
import com.re.bikemanagement.filehandler.FileManager;

import java.util.*;

public class BikeService {

    private static final String BIKES_FILE = "data/bikes.json";
    private final List<Bike> bikes = new ArrayList<>();

    public BikeService() {
        initializeBikes();
        loadBookedStateFromFile();
    }

    private void initializeBikes() {
        bikes.add(new ClassicBike("B001", "Classic 350",
            193000,
            "https://images.unsplash.com/photo-1627092151605-592fec7d6a5c?w=1080&fit=crop",
            "Timeless design meets modern engineering in the most beloved RE.",
            349));
        bikes.add(new ClassicBike("B002", "Standard 350",
            173000,
            "https://images.unsplash.com/photo-1610986701831-2fb0aa19842f?w=1080&fit=crop",
            "The iconic thumper that started it all. Raw, powerful and timeless.",
            349));
        bikes.add(new CruiserBike("B003", "Meteor 350",
            210000,
            "https://images.unsplash.com/photo-1604537158756-3a726ea892fc?w=1080&fit=crop",
            "A laid-back cruiser for the open road, blending comfort and style.",
            349));
        bikes.add(new CruiserBike("B004", "Super Meteor 650",
            360000,
            "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=1080&fit=crop",
            "Grand touring power with Royal Enfield's unmistakable soul.",
            648));
        bikes.add(new CruiserBike("B005", "Hunter 350",
            150000,
            "https://images.unsplash.com/photo-1568205612803-0ed7f5aed00d?w=1080&fit=crop",
            "Urban legend. Lightweight, nimble and born for city streets.",
            349));
        bikes.add(new AdventureBike("B006", "Himalayan 450",
            285000,
            "https://images.unsplash.com/photo-1622185135505-2d795003994a?w=1080&fit=crop",
            "Built for adventure. Dominate every terrain with unstoppable confidence.",
            452));
        bikes.add(new AdventureBike("B007", "Guerrilla 450",
            299000,
            "https://images.unsplash.com/photo-1599819811279-d5ad9cecc91b?w=1080&fit=crop",
            "Stripped down, powered up. The urban streetfighter reborn.",
            452));
        bikes.add(new SportsBike("B008", "Continental GT 650",
            320000,
            "https://images.unsplash.com/photo-1609630875171-b1321377ee65?w=1080&fit=crop",
            "A pure café racer spirit. Elegant, fast and built for performance riding.",
            648));
    }

    private void loadBookedStateFromFile() {
        try {
            String json = FileManager.readFromFile(BIKES_FILE);
            if (json == null || json.trim().equals("[]") || json.trim().isEmpty()) return;

            // Simple parsing: find "id":"B00X" and "booked":true pairs
            String[] entries = json.split("(?<=\\}),\\s*(?=\\{)");
            for (String entry : entries) {
                String id = extractValue(entry, "id");
                String bookedStr = extractValue(entry, "booked");
                if (id != null && "true".equals(bookedStr)) {
                    for (Bike bike : bikes) {
                        if (bike.getId().equals(id)) {
                            bike.setBooked(true);
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("[BikeService] Could not load state from file: " + e.getMessage());
        }
    }

    private String extractValue(String json, String key) {
        String search = "\"" + key + "\":";
        int idx = json.indexOf(search);
        if (idx < 0) return null;
        int start = idx + search.length();
        // skip whitespace
        while (start < json.length() && json.charAt(start) == ' ') start++;
        if (start >= json.length()) return null;
        char first = json.charAt(start);
        if (first == '"') {
            int end = json.indexOf('"', start + 1);
            if (end < 0) return null;
            return json.substring(start + 1, end);
        } else {
            int end = start;
            while (end < json.length() && json.charAt(end) != ',' && json.charAt(end) != '}') end++;
            return json.substring(start, end).trim();
        }
    }

    public synchronized void persistBikesToFile() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < bikes.size(); i++) {
            sb.append(bikes.get(i).toJson());
            if (i < bikes.size() - 1) sb.append(",");
        }
        sb.append("]");
        FileManager.writeToFile(BIKES_FILE, sb.toString());
    }

    public List<Bike> getAllBikes() {
        return Collections.unmodifiableList(bikes);
    }

    public Bike getBikeById(String id) throws BikeNotFoundException {
        for (Bike bike : bikes) {
            if (bike.getId().equals(id)) return bike;
        }
        throw new BikeNotFoundException(id);
    }

    public synchronized void markBikeAsBooked(String id) throws BikeNotFoundException, BikeAlreadyBookedException {
        Bike bike = getBikeById(id);
        if (bike.isBooked()) {
            throw new BikeAlreadyBookedException(bike.getName());
        }
        bike.setBooked(true);
        persistBikesToFile();
    }

    public String getAllBikesJson() {
        StringBuilder sb = new StringBuilder("[");
        List<Bike> all = getAllBikes();
        for (int i = 0; i < all.size(); i++) {
            sb.append(all.get(i).toJson());
            if (i < all.size() - 1) sb.append(",");
        }
        sb.append("]");
        return sb.toString();
    }
}
