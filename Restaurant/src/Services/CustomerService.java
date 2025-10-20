package Services;

import Models.Customer;
import Models.User;
import ServicesContracts.ICustomerService;

import java.util.List;

public class CustomerService implements ICustomerService {
    @Override
    public String ViewMenu() {
        return "";
    }

    @Override
    public void MakeOrder(String dishName, int quantity) {

    }

    @Override
    public List<Customer> getCustomers() {
        return List.of();
    }

    @Override
    public void register(User user) {

    }
}
