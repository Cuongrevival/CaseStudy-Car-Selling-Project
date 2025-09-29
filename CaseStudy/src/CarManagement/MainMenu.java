package CarManagement;

import CarRental.Car;
import Customer.*;

import java.util.Scanner;

public class MainMenu {

    private final ShareData shareData;

    public MainMenu() {
        this.shareData = new ShareData();
        initializeData();
    }

    public void mainMenu() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Customer Management");
            System.out.println("2. Car Management");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    new CustomerMenu(shareData).customerMenu();
                    break;
                case 2:
                    new CarMenu(shareData).carMenu();
                    break;
                case 0:
                    System.out.println("\nThank you for using the Car Rental System!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void initializeData() {

        shareData.addCustomer(new NormalCustomer("CRC-001", "Hoàng Văn Kiên"));
        shareData.addCustomer(new VIPCustomer("CRC-123", "Nguyễn Hồng Hà", 38));


        shareData.addCar(new Car("C001", "Toyota", "Camry", 60.0));
        shareData.addCar(new Car("C002", "Honda", "Accord", 70.0));
        shareData.addCar(new Car("C003", "Mahindra", "Thar", 150.0));
    }
}
