package com.app.logisticchainback.repositories;

import com.app.logisticchainback.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ClientRepository extends JpaRepository<Client, Long> {
}
