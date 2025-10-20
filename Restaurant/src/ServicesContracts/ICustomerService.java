package ServicesContracts;

import Models.Customer;

import java.util.List;

public interface ICustomerService extends Registerable {
    String ViewMenu();

    void MakeOrder(String dishName , int quantity);

    List<Customer> getCustomers();

}
