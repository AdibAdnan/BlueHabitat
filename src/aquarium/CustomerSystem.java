package aquarium;

import java.util.ArrayList;

/* Stores customers and manages them */
public class CustomerSystem {

    private ArrayList<Customer> customers = new ArrayList<>();

    public void setCustomerList(ArrayList<Customer> customerList) {
        this.customers = customerList;
    }

    public ArrayList<Customer> getCustomerList() {
        return customers;
    }

    public boolean addCustomer(Customer customer) {
        /* Makes necessary checks and adds customer */
        if (customer == null) {
            return false;
        }
        return false;
    }

    public boolean removeCustomer(String id) {
        if (id == null) {
            return false;
        }
        /* Makes necessary changes to customer array after remove */
        return false;
    }

    public Customer searchCustomer(String id) {
        if (id == null) {
            return null;
        }

        for (Customer customer : customers) {
            if (customer.getId().equals(id)) {
                return customer;
            }
        }

        return null;
    }

    public Customer findByEmail(String email) {
        if (email == null) {
            return null;
        }

        for (Customer customer : customers) {
            if (customer.getEmail().equalsIgnoreCase(email)) {
                return customer;
            }
        }

        return null;
    }

    public String displayCustomers() {
        if (customers.isEmpty()) {
            return "No customers registered.";
        }
        /* Returns string for customers  */

        return "";
    }

    public boolean banCustomer(String id) {
        Customer customer = searchCustomer(id);

        if (customer == null) {
            return false;
        }
        
        customer.setBanned(true);
        return true;
    }
}