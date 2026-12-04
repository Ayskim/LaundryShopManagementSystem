package laundryshop.service;

import java.util.List;
import laundryshop.dao.CustomerDAO;
import laundryshop.model.Customer;

public class CustomerService {

    private final CustomerDAO customerDAO = new CustomerDAO();

    public List<Customer> getAllCustomers() {
        return customerDAO.getAllCustomers();
    }

    public boolean addCustomer(Customer customer) {
        if (!isValid(customer)) {
            return false;
        }
        return customerDAO.addCustomer(customer);
    }

    public boolean updateCustomer(Customer customer) {
        if (customer.getCustomerId() <= 0 || !isValid(customer)) {
            return false;
        }
        return customerDAO.updateCustomer(customer);
    }

    public boolean deleteCustomer(int customerId) {
        if (customerId <= 0) {
            return false;
        }
        return customerDAO.deleteCustomer(customerId);
    }

    private boolean isValid(Customer customer) {
        return customer != null
                && customer.getFirstName() != null
                && !customer.getFirstName().trim().isEmpty()
                && customer.getLastName() != null
                && !customer.getLastName().trim().isEmpty()
                && customer.getPhone() != null
                && !customer.getPhone().trim().isEmpty();
    }
}
