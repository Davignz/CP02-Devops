package com.fiap.dimdim_webapp.Repository;

import com.fiap.dimdim_webapp.Model.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Integer> { }