package com.re.bikemanagement.filehandler;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class FileManager {

    public static void writeToFile(String filePath, String content) {
        try {
            Files.createDirectories(Paths.get(filePath).getParent());
            Files.writeString(Paths.get(filePath), content);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }

    public static String readFromFile(String filePath) {
        try {
            if (!Files.exists(Paths.get(filePath))) return "[]";
            return Files.readString(Paths.get(filePath));
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            return "[]";
        }
    }

    public static void appendBooking(String filePath, String bookingJson) {
        try {
            String existing = readFromFile(filePath).trim();
            List<String> entries = new ArrayList<>();
            if (!existing.equals("[]") && existing.length() > 2) {
                String inner = existing.substring(1, existing.length() - 1).trim();
                if (!inner.isEmpty()) {
                    for (String part : inner.split("(?<=\\}),\\s*(?=\\{)")) {
                        entries.add(part.trim());
                    }
                }
            }
            entries.add(bookingJson);
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < entries.size(); i++) {
                sb.append(entries.get(i));
                if (i < entries.size() - 1) sb.append(",");
            }
            sb.append("]");
            writeToFile(filePath, sb.toString());
        } catch (Exception e) {
            System.err.println("Error appending booking: " + e.getMessage());
        }
    }
}
