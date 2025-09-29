package CarManagement;

import CarRental.*;
import Customer.*;

import java.util.ArrayList;

public class ShareData {
    protected ArrayList<Customer> customers;
    protected ArrayList<Car> cars;
    protected ArrayList<Rental> rentals;

    public ShareData() {
        customers = new ArrayList<>();
        rentals = new ArrayList<>();
        cars = new ArrayList<>();
    }
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }
    public void addCar(Car car) {
        cars.add(car);
    }
}


