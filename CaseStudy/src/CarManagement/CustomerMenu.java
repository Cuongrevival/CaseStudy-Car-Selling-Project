package CarManagement;

import CSVFile.CustomerCSV;
import CSVFile.RentalCSV;
import CarRental.Car;
import CarRental.Rental;
import Customer.Customer;
import Customer.NormalCustomer;
import Customer.VIPCustomer;
import Validate.Validate;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import java.util.Date;
import java.util.Iterator;
import java.util.Scanner;
import java.util.function.Function;

public class CustomerMenu extends Validate {
    private final ShareData shareData;
    Scanner scanner = new Scanner(System.in);

    public CustomerMenu(ShareData shareData) {
        this.shareData = shareData;
    }

    public void customerMenu() {
        while (true) {
            System.out.println("\n===== CUSTOMER MANAGEMENT(ID Requirement - CRC-XXX(X is a number)) =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Remove Customer");
            System.out.println("3. Update Customer");
            System.out.println("4. Display Customers");
            System.out.println("5. Save Customers to CSV");
            System.out.println("6. View All Cars a Customer Rented");
            System.out.println("7. Rent a Car for Customer");
            System.out.println("8. Read information from CSV");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addNewCustomer();
                    break;
                case 2:
                    removeCustomerById();
                    break;
                case 3:
                    updateCustomerInfo();
                    break;
                case 4:
                    displayCustomers();
                    break;
                case 5:
                    CustomerCSV.saveCustomersToCSV("Customer.csv", shareData.customers);
                    break;
                case 6:
                    displayCustomerRentals();
                    break;
                case 7:
                    rentCarForCustomer();
                    break;
                case 8:
                    CustomerCSV.loadCustomersFromCSV("Customer.csv", shareData.customers);
                    break;
                case 0:
                    return; // Quay lại menu chính
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private String validateInput(String prompt, Function<String, Boolean> validator) {
        return getString(prompt, validator);
    }

    static String getString(String prompt, Function<String, Boolean> validator) {
        Scanner scanner = new Scanner(System.in);
        String input;
        int attempts = 0;
        final int MAX_ATTEMPTS = 5;
        do {
            System.out.println(prompt);
            input = scanner.nextLine();
            if (validator.apply(input)) {
                return input;
            }
            attempts++;
            System.err.println("Try again");
        } while (attempts < MAX_ATTEMPTS);
        System.out.println("Too many fail attempts");
        return null;
    }

    public void addCustomer(Customer customer) {
        shareData.customers.add(customer);
    }

    public void updateCustomer(String customerId, String newName) {
        for (Customer customer : shareData.customers) {
            if (customer.getCustomerId().equals(customerId)) {
                customer.setName(newName);
                System.out.println("Customer updated successfully.");
                return;
            }
        }
        System.out.println("Customer not found.");
    }

    private Car findCarById(String carId) {
        for (Car car : shareData.cars) {
            if (car.getCarId().equals(carId)) {
                return car;
            }
        }
        return null;
    }

    public void rentCar(Car car, Customer customer, int days) {
        if (car.isAvailable()) {
            car.rent();
            shareData.rentals.add(new Rental(car, customer, days));
        } else {
            System.out.println("Car is not available for rent.");
        }
    }



    private boolean isDuplicateCustomerID(String customerID) {
        for (Customer customer : shareData.customers) {
            if (customer.getCustomerId().equals(customerID)) {
                return true; // Trùng ID
            }
        }
        return false;
    }

    private void addNewCustomer() {
        String customerID;
        do {
             customerID = validateInput("Enter customer ID: ", this::validateCustomerID);
            if (customerID == null) return;
            if (isDuplicateCustomerID(customerID)) {
                System.err.println("Customer ID is already in use.");
                customerID = null;
            }
        } while (customerID == null);
        String customerName = validateInput("Enter customer name: ", this::validateCustomerName);
        if (customerName == null) return;
        Customer newCustomer = null;
        System.out.print("Are you a new customer? (y/n): ");
        String answer = scanner.nextLine();
        if (answer.equalsIgnoreCase("y")) {
            newCustomer = new NormalCustomer(customerID, customerName);
        } else if (answer.equalsIgnoreCase("n")) {
            int years;
            while (true) {
                try {
                    System.out.print("How many years have you been our customer? ");
                    years = Integer.parseInt(scanner.nextLine());
                    if (years < 0) {
                        System.err.println("Years cannot be negative. Please enter a valid number.");
                    } else {
                        break;
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Invalid input. Please enter a valid number.");
                }
            }
            newCustomer = new VIPCustomer(customerID, customerName, years);
        }

        addCustomer(newCustomer);
        System.out.println("Customer added successfully.");
    }


    private void updateCustomerInfo() {
        String customerId = validateInput("Enter customer ID: ", this::validateCustomerID);
        if (customerId == null) return;
        Customer existingCustomer = null;
        for (Customer customer : shareData.customers) {
            if (customer.getCustomerId().equals(customerId)) {
                existingCustomer = customer;
                break;
            }
        }

        if (existingCustomer == null) {
            System.err.println("Customer not found.");
            return;
        }
        String newCustomerName = validateInput("Enter new Customer Name: ", this::validateCustomerName);
        if (newCustomerName == null) return;
        updateCustomer(customerId, newCustomerName);
        System.out.print("Are you a new rent? (y/n): ");
        String answer = scanner.nextLine();

        if (answer.equalsIgnoreCase("y")) {
            if (existingCustomer instanceof NormalCustomer) {
                existingCustomer.setName(newCustomerName);
            } else {
                shareData.customers.remove(existingCustomer);
                shareData.customers.add(new NormalCustomer(customerId, newCustomerName));
            }
        } else if (answer.equalsIgnoreCase("n")) {
            System.out.print("How long did you rent our cars? (years): ");
            int years;
            while (true) {
                try {
                    years = Integer.parseInt(scanner.nextLine());
                    break;
                } catch (NumberFormatException e) {
                    System.err.println("Invalid input! Please enter a valid number.");
                }
            }

            if (existingCustomer instanceof VIPCustomer) {
                existingCustomer.setName(newCustomerName);
                ((VIPCustomer) existingCustomer).setYearsOfRentingCars(years);
            } else {
                shareData.customers.remove(existingCustomer);
                shareData.customers.add(new VIPCustomer(customerId, newCustomerName, years));
            }
        }

        System.out.println("Customer updated successfully.");
    }


    private void removeCustomerById() {
        String customerId = validateInput("Enter customer ID: ", this::validateCustomerID);
        if (customerId == null) return;

        Iterator<Customer> iterator = shareData.customers.iterator();
        while (iterator.hasNext()) {
            Customer customer = iterator.next();
            if (customer.getCustomerId().equals(customerId)) {
                iterator.remove();
                System.out.println("Customer removed successfully.");
                return;
            }
        }

        System.err.println("Customer not found.");
    }

    private void displayCustomers() {
        if (shareData.customers.isEmpty()) {
            System.out.println("No customers available.");
            return;
        }

        System.out.printf("%-10s | %-20s | %-10s%n", "Customer ID", "Name", "Type");
        System.out.println("----------------------------------------");

        for (Customer customer : shareData.customers) {
            String type = (customer instanceof VIPCustomer) ? ((VIPCustomer) customer).visaReceived() : ((NormalCustomer) customer).visaReceived();
            System.out.printf("%-10s | %-20s | %-10s%n", customer.getCustomerId(), customer.getName(), type);
        }
    }

    private void displayCustomerRentals() {
        String customerId = validateInput("Enter Customer ID: ", this::validateCustomerID);
        if (customerId == null) {
            return;
        }
        Customer foundCustomer = null;
        for (Customer customer : shareData.customers) {
            if (customer.getCustomerId().equals(customerId)) {
                foundCustomer = customer;
                break;
            }
        }

        if (foundCustomer == null) {
            System.out.println("Customer ID not found.");
        } else {
            System.out.println("\n== Cars Rented by " + foundCustomer.getName() + " ==\n");
            boolean hasRentals = false;

            for (Rental rental : shareData.rentals) {
                if (rental.getCustomer().equals(foundCustomer)) {
                    System.out.println("Customer " + foundCustomer.getCustomerId() + " has been rented " + rental.getCar().getCarId() + ".");
                    hasRentals = true;
                }
            }

            if (!hasRentals) {
                System.out.println("This customer has not rented any cars.");
            }
        }
    }

    private void rentCarForCustomer() {
        ArrayList<Customer> rentedCustomers = new ArrayList<>();
        ArrayList<Car> rentedCars = new ArrayList<>();
        String customerId = validateInput("Enter Customer ID: ", this::validateCustomerID);
        if (customerId == null) return;
        Customer askedCustomer = null;
        for (Customer customer : shareData.customers) {
            if (customer.getCustomerId().equals(customerId)) {
                askedCustomer = customer;
                break;
            }
        }
        if (askedCustomer == null) {
            System.out.println("Customer not found.");
        }
        System.out.println("\n Available Cars: ");
        for (Car car : shareData.cars) {
            if (car.isAvailable()) {
                System.out.println(car.getCarId() + " " + car.getBrand() + " " +
                        car.getModel() + " " + car.getBasePricePerDay());
            }
        }
        String carId = validateInput("Enter Car ID: ", this::validateCarID);
        if (carId == null) return;
        Car selectedCar = findCarById(carId);
        if (selectedCar == null || !selectedCar.isAvailable()) {
            System.out.println("Car not found.");
        }
        System.out.print("Enter rental duration (days): ");
        int rentalDays = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter rental start date (dd/MM/yyyy): ");
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        dateFormat.setLenient(false); //Ngăn chặn sự linh hoạt của thông tin ngày tháng năm nhập vào
        Date startDate;
        String startDateStr = scanner.nextLine();
        while (true) {
            try {
                startDate = dateFormat.parse(startDateStr);
                break; // Nếu như đúng ngày tháng năm nhập vào (theo thực tế), thoát khỏi vòng lặp.
            } catch (ParseException e) {
                System.err.println("Invalid date. Please enter in dd/MM/yyyy format: ");
                startDateStr = scanner.nextLine();//Yêu cầu nhập lại
            }
        }

        long returnTime = startDate.getTime() + (long) rentalDays * 24 * 60 * 60 * 1000;
        Date returnDate = new Date(returnTime);
        String returnDateStr = dateFormat.format(returnDate);
        if (selectedCar != null && askedCustomer != null) {
            rentCar(selectedCar, askedCustomer, rentalDays);
            System.out.println("\n===== Customer Rent =====");
            System.out.println("Customer ID: " + askedCustomer.getCustomerId());
            System.out.println("Customer Name: " + askedCustomer.getName());
            System.out.println("Car ID: " + selectedCar.getCarId());
            System.out.println("Car Name: " + selectedCar.getBrand() + " " + selectedCar.getModel());
            System.out.println("Car Price: " + selectedCar.getBasePricePerDay() * rentalDays);
            System.out.println("Start Date: " + startDateStr);
            System.out.println("End Date: " + returnDateStr);
            rentedCustomers.add(askedCustomer);
            rentedCars.add(selectedCar);
            System.out.println("Car rented successfully.");
        }
        RentalCSV.saveRentalsToCSV("Rentals.csv", rentedCustomers, rentedCars, startDateStr, returnDateStr);
        RentalCSV.loadRentalsFromCSV("Rentals.csv");
    }

}


