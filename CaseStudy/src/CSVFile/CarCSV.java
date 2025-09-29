package CSVFile;

import CarRental.Car;

import java.io.*;
import java.util.ArrayList;

public class CarCSV {
    public static void saveCarsToCSV(String filename, ArrayList<Car> cars) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("Car ID,Brand,Model,Price Per Day\n");

            for (Car car : cars) {
                writer.write(car.getCarId() + "," +
                        car.getBrand() + "," +
                        car.getModel() + "," +
                        car.getBasePricePerDay());
                writer.newLine();
            }

            System.out.println("Car list written to CSV: " + filename);
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
        }
    }

    public static void loadCarsFromCSV(String filename, ArrayList<Car> cars) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            br.readLine();

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length != 4) {
                    System.err.println("Skipping invalid line: " + line);
                    continue;
                }

                String id = data[0];
                String brand = data[1];
                String model = data[2];

                double price;
                try {
                    price = Double.parseDouble(data[3]);
                } catch (NumberFormatException e) {
                    System.err.println("Invalid price format for car: " + id);
                    continue;
                }

                Car car = new Car(id, brand, model, price);
                cars.add(car);
                System.out.println("Loaded car: " + id + " " + brand + " " + model + " " + price);
            }

            System.out.println("Car list loaded from CSV: " + filename);
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + filename);
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}
