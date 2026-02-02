package bank.repository.impl;

import bank.domain.Client;
import bank.repository.ClientRepository;

import java.util.ArrayList;
import java.util.List;

public class ClientRepositoryImpl implements ClientRepository {

    private List<Client> clients = new ArrayList<>();

    public void add(Client client) {
        clients.add(client);
    }

    public Client findById(int id) {
        return clients.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<Client> findAll() {
        return clients;
    }
}
