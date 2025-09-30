package org.dzianisbova.accessingdatajpa;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CustomerRepositorySpringData {
    private final CustomerRepository repository;
    private static final Logger logger = LoggerFactory.getLogger(CustomerRepositorySpringData.class);

    public CustomerRepositorySpringData(CustomerRepository repository) {
        this.repository = repository;
    }

    public List<Customer> findByLastName(String lastName) {
        logger.info("Called findByLastName with parameter: {}", lastName);
        List<Customer> result = repository.findByLastName(lastName);
        logger.info("findByLastName returned {} results", result.size());
        return result;
    }

    public Customer findTopByOrderByIdDesc() {
        logger.info("Called findTopByOrderByIdDesc");
        Customer result = repository.findTopByOrderByIdDesc();
        logger.info("findTopByOrderByIdDesc returned customer with id: {}", result != null ? result.getId() : "null");
        return result;
    }

    public List<Customer> findByFirstNameStartingWith(String prefix) {
        logger.info("Called findByFirstNameStartingWith with prefix: {}", prefix);
        List<Customer> result = repository.findByFirstNameStartingWith(prefix);
        logger.info("findByFirstNameStartingWith returned {} results", result.size());
        return result;
    }

    public List<Customer> findByLastNameContains(String substring) {
        logger.info("Called findByLastNameContains with substring: {}", substring);
        List<Customer> result = repository.findByLastNameContains(substring);
        logger.info("findByLastNameContains returned {} results", result.size());
        return result;
    }

    public List<Customer> findByFirstNameIn(List<String> names) {
        logger.info("Called findByFirstNameIn with names: {}", names);
        List<Customer> result = repository.findByFirstNameIn(names);
        logger.info("findByFirstNameIn returned {} results", result.size());
        return result;
    }

    public Integer countCustomersByLastName(String lastName) {
        logger.info("Called countCustomersByLastName with lastName: {}", lastName);
        Integer count = repository.countCustomersByLastName(lastName);
        logger.info("countCustomersByLastName returned count: {}", count);
        return count;
    }

    public void deleteByLastName(String lastName) {
        logger.info("Called deleteByLastName with lastName: {}", lastName);
        repository.deleteByLastName(lastName);
        logger.info("deleteByLastName completed");
    }

    public List<Customer> findByLastNameNot(String lastnames) {
        logger.info("Called findByLastNameNot with lastnames: {}", lastnames);
        List<Customer> result = repository.findByLastNameNot(lastnames);
        logger.info("findByLastNameNot returned {} results", result.size());
        return result;
    }
}
