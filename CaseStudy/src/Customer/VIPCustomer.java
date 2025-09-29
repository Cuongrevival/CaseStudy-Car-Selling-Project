package Customer;

import Customer.Visa.Visa;

public class VIPCustomer extends Customer implements Visa {
    private int yearsOfRentingCars;

    public VIPCustomer(String customerId, String name, int yearsOfRentingCars) {
        super(customerId, name);
        this.yearsOfRentingCars = yearsOfRentingCars;
    }

    public int getYearsOfRentingCars() {
        return yearsOfRentingCars;
    }

    public void setYearsOfRentingCars(int yearsOfRentingCars) {
        this.yearsOfRentingCars = yearsOfRentingCars;
    }

    @Override
    public String visaReceived() {
        if (yearsOfRentingCars > 10 && yearsOfRentingCars < 20) {
            return "Bronze Visa";
        } else if (yearsOfRentingCars < 40 && yearsOfRentingCars > 20) {
            return "Silver Visa";
        } else {
            return "Gold Visa";
        }
    }
}
