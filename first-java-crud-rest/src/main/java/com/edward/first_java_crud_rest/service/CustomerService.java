package com.edward.first_java_crud_rest.service;

import com.edward.first_java_crud_rest.model.Customer;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final List<Customer> customers = new ArrayList<>();

    public CustomerService() {
        customers.add(new Customer(1L, "John", "Smith", "john@test.com"));
        customers.add(new Customer(2L, "Anna", "Nowak", "anna@test.com"));
    }

    public List<Customer> getAllCustomers() {
        return customers;
    }

    public Optional<Customer> getCustomer(Long id) {
        return customers.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }

    public Customer createCustomer(Customer customer) {
        customer.setId((long) (customers.size() + 1));
        customers.add(customer);
        return customer;
    }

    public Customer updateCustomer(Long id, Customer updatedCustomer) {
        Customer customer = getCustomer(id).orElseThrow();

        customer.setFirstName(updatedCustomer.getFirstName());
        customer.setLastName(updatedCustomer.getLastName());
        customer.setEmail(updatedCustomer.getEmail());

        return customer;
    }

    public void deleteCustomer(Long id) {
        customers.removeIf(c -> c.getId().equals(id));
    }

    public List<Customer> findByName(String name) {
        return customers.stream()
                .filter(c -> c.getFirstName().toLowerCase()
                        .contains(name.toLowerCase()))
                .toList();
    }
}