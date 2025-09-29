package CSVFile;

import Customer.*;

import java.io.*;
import java.util.ArrayList;

public class CustomerCSV {
    public static void saveCustomersToCSV(String filename, ArrayList<Customer> customers) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("Customer ID,Name,Type,Years\n");

            for (Customer customer : customers) {
                String type;
                String years = "";

                if (customer instanceof VIPCustomer) {
                    type = "VIP";
                    years = String.valueOf(((VIPCustomer) customer).getYearsOfRentingCars());
                } else {
                    type = "Normal";
                }

                writer.write(customer.getCustomerId() + "," +
                        customer.getName() + "," +
                        type + (type.equals("VIP") ? "," + years : ""));
                writer.newLine();
            }

            System.out.println("Customer list written to CSV: " + filename);
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
        }
    }

    public static void loadCustomersFromCSV(String filename, ArrayList<Customer> customers) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            br.readLine(); // Skip header

            while ((line = br.readLine()) != null) {
                String[] lineArr = line.split(",");
                if (lineArr.length < 3) {
                    continue;
                }

                String customerId = lineArr[0];
                String name = lineArr[1];
                String type = lineArr[2];
                int years = 0;

                if (type.equals("VIP") && lineArr.length == 4) {
                    try {
                        years = Integer.parseInt(lineArr[3]);
                    } catch (NumberFormatException e) {
                        System.err.println("Invalid year format for VIP customer: " + customerId);
                        continue;
                    }
                }

                Customer customer;
                if (type.equals("VIP")) {
                    customer = new VIPCustomer(customerId, name, years);
                } else {
                    customer = new NormalCustomer(customerId, name);
                }

                customers.add(customer);
                System.out.println("Loaded customer: " + customerId + " " + name + " (" + type + ")");
            }

            System.out.println("Customer list loaded from CSV: " + filename);
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + filename);
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}
