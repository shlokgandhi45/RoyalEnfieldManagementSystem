package com.re.bikemanagement.services;

import java.io.*;

public class FileService {

    public static void saveToFile(String data) {
        try {
            FileWriter fw = new FileWriter("booking.txt", true);
            fw.write(data + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("Error writing file");
        }
    }

    public static void readFile() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("booking.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error reading file");
        }
    }
}