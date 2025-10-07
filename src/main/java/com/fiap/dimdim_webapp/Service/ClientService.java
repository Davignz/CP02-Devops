package com.fiap.dimdim_webapp.Service;

import com.fiap.dimdim_webapp.Model.Client;
import com.fiap.dimdim_webapp.Repository.ClientRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClientService {
    private final ClientRepository repository;

    public ClientService(ClientRepository repository) {
        this.repository = repository;
    }

    public List<Client> findAll() {
        return repository.findAll();
    }

    public Client findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Client not found"));
    }

    public Client create(Client client) {
        client.setId(null);
        return repository.save(client);
    }

    public Client update(Integer id, Client client) {
        Client existing = findById(id);
        existing.setName(client.getName());
        existing.setEmail(client.getEmail());
        return repository.save(existing);
    }

    public void delete(Integer id) {
        Client existing = findById(id);
        repository.delete(existing);
    }
}