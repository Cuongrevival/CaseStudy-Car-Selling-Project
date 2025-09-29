package CarManagement;

import CSVFile.CarCSV;
import CarRental.Car;

import Validate.Validate;

import java.util.Iterator;
import java.util.Scanner;
import java.util.function.Function;

import static CarManagement.CustomerMenu.getString;

public class CarMenu extends Validate {
    private final ShareData shareData;

    public CarMenu(ShareData shareData) {
        this.shareData = shareData;
    }

    Scanner scanner = new Scanner(System.in);

    public void carMenu() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== CAR MANAGEMENT (ID Requirement - CXXX(X is a number) =====");
            System.out.println("1. Add Car");
            System.out.println("2. Delete Car");
            System.out.println("3. Update Car");
            System.out.println("4. Display Car Rental List");
            System.out.println("5. Save Cars to CSV");
            System.out.println("6. Return a Car");
            System.out.println("7. Read Cars From CSV");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addNewCar();
                    break;
                case 2:
                    deleteCar();
                    break;
                case 3:
                    updateCarInfo();
                    break;
                case 4:
                    displayCars();
                    break;
                case 5:
                    CarCSV.saveCarsToCSV("Car.csv", shareData.cars);

                    break;
                case 6:
                    returnCarById();
                    break;
                case 7:
                    CarCSV.loadCarsFromCSV("Car.csv", shareData.cars);
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void displayCars() {

        System.out.println("\n== Display Car Rentals ==\n");
        for (Car car : shareData.cars) {
            System.out.println(car.getCarId() + "|" + car.getBrand() + "|" + car.getModel() + "|" + car.getBasePricePerDay());
        }
    }

    private void returnCarById() {
        System.out.print("\nEnter the car ID you want to return: ");

        String carId = scanner.nextLine();
        Car carToReturn = findCarById(carId);

        if (carToReturn == null || carToReturn.isAvailable()) {
            System.err.println("Invalid car ID or car is not rented.");

        } else {
            returnCar(carToReturn);
            System.out.println("Car returned successfully.");
        }
    }

    private Car findCarById(String carId) {
        for (Car car : shareData.cars) {
            if (car.getCarId().equals(carId)) {
                return car;
            }
        }
        return null;
    }

    public void returnCar(Car car) {
        car.returnCar();
        shareData.rentals.removeIf(rental -> rental.getCar() == car);
    }

    private void updateCarInfo() {
        String carId = validateInput("Enter Car ID: ", this::validateCarID);
        if (carId == null) {
            return;
        }
        Car car = findCarById(carId);
        if (car == null) {
            System.err.println("Invalid Car ID or car is not rented.");
        } else {
            System.out.print("Enter new model (leave blank to keep current): ");
            String model = scanner.nextLine();
            if (!model.isEmpty()) car.setModel(model);

            System.out.print("Enter new price (leave blank to keep current): ");
            String priceInput = scanner.nextLine();
            if (!priceInput.isEmpty()) {
                try {
                    double price = Double.parseDouble(priceInput);
                    car.setBasePricePerDay(price);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid price. Keeping current value.");
                }
            }

            System.out.println("Car updated successfully.");
        }
    }

    private void addNewCar() {
        String carId;
        do {
            carId = validateInput("Enter car ID: ", this::validateCarID);
            if (carId == null) return;
            if (checkDuplicateCarID(carId)) {
                System.err.println("Car ID is already in use.");
                carId = null;
            }
        } while (carId == null);
        String brand = validateInput("Enter Car Brand: (Toyota/Honda/Mahindra)", this::validateCarType);
        if (brand == null) return;
        System.out.print("Enter Car Model: ");
        String model = new Scanner(System.in).nextLine();

        System.out.print("Enter Car Rental Price Per Day: ");
        double price = new Scanner(System.in).nextDouble();

        shareData.cars.add(new Car(carId, brand, model, price));
        System.out.println("Car added successfully.");
    }

    private void deleteCar() {
        String carId = validateInput("Enter car's ID to delete: ", this::validateCarID);
        if (carId == null) return;

        Iterator<Car> iterator = shareData.cars.iterator();
        while (iterator.hasNext()) {
            Car car = iterator.next();
            if (car.getCarId().equals(carId)) {
                iterator.remove();
                System.out.println("Car deleted successfully.");
            }
        }
        System.err.println("Car not found.");
    }

    private String validateInput(String prompt, Function<String, Boolean> validator) {
        return getString(prompt, validator);
    }


    public boolean checkDuplicateCarID(String carID) {
        for (Car car : shareData.cars) {
            if (car.getCarId().equals(carID)) {
                return true;
            }
        }
        return false;
    }
}
