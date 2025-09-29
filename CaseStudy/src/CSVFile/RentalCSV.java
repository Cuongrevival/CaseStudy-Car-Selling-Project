package CSVFile;

import CarRental.Car;
import Customer.Customer;

import java.io.*;
import java.util.ArrayList;

public class RentalCSV {
    public static void saveRentalsToCSV(String filename, ArrayList<Customer> customers, ArrayList<Car> cars, String rentalDate, String returnDate) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            bw.write("Customer ID, Customer Name, Car ID, Car Name, Car Model, Rental Days, Available, Start Date, Return Date\n");
            for (Customer customer : customers) {
                for (Car car : cars) {
                    bw.write(customer.getCustomerId() + ", " + customer.getName()
                            + ", " + car.getCarId() + ", " + car.getBrand() + ", " + car.getModel() + ", " +
                            car.getBasePricePerDay() + ", " + (car.isAvailable() ? "Yes" : "No") + ", " +
                            rentalDate + ", " + returnDate + "\n");

                }
            }
            bw.newLine();
            System.out.println("Rentals saved to CSV successfully.");
        } catch (IOException e) {
            System.err.println("Error writing to CSV file.");
        }
    }

    public static void loadRentalsFromCSV(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length != 9) {
                    continue;
                }
                String customerId = data[0];
                String customerName = data[1];
                String carId = data[2];
                String carBrand = data[3];
                String carModel = data[4];
                double carBasePrice = Double.parseDouble(data[5]);
                boolean isAvailable = data[6].equalsIgnoreCase("Yes");
                String rentalDate = data[7];
                String returnDate = data[8];
                System.out.println("Customer ID: " + customerId);
                System.out.println("Customer Name: " + customerName);
                System.out.println("Car ID: " + carId);
                System.out.println("Car Brand: " + carBrand);
                System.out.println("Car Model: " + carModel);
                System.out.println("Car Price Per Day: " + carBasePrice);
                System.out.println("Car Available: " + (isAvailable ? "Yes" : "No"));
                System.out.println("Rental Date: " + rentalDate);
                System.out.println("Return Date: " + returnDate);
            }

            System.out.println("Finished reading CSV file.");
        } catch (Exception e) {
            System.err.println("Error reading CSV file.");
        }
    }
}


