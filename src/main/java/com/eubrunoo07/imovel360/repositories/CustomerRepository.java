package com.eubrunoo07.imovel360.repositories;

import com.eubrunoo07.imovel360.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
