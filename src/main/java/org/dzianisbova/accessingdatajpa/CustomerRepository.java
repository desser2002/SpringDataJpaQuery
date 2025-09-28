package org.dzianisbova.accessingdatajpa;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.CrudRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface CustomerRepository extends CrudRepository<Customer, Long> {

    List<Customer> findByLastName(String lastName);

    Customer findById(long id);

    Customer findTopByOrderByIdDesc();

    List<Customer> findByFirstNameStartingWith(String prefix);
    List<Customer> findByLastNameContains(String substring);
    List<Customer> findByFirstNameIn(List<String> names);

    Integer countCustomersByLastName(String lastName);
    @Transactional
    @Modifying
    void deleteByLastName(String lastName);

   List<Customer> findByLastNameNot(String lastnames);
}
