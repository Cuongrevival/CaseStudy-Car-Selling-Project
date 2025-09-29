package Customer;

import Customer.Visa.Visa;

public class NormalCustomer extends Customer implements Visa {
    public NormalCustomer(String customerId, String name) {
        super(customerId, name);
    }

    @Override
    public String visaReceived() {
        return "Normal Visa";
    }
}
