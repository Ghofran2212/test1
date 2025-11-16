package tn.esprit.tpcafeghofranhajjej.services;
import lombok.AllArgsConstructor;
import lombok.Builder;
import org.springframework.stereotype.Service;
import tn.esprit.tpcafeghofranhajjej.entities.Client;
import tn.esprit.tpcafeghofranhajjej.reposotires.ClientRepository;

import java.util.List;

@Service
@AllArgsConstructor
@Builder
public class ClientServiceImpl implements IClientService {

    private final ClientRepository clientRepository;

    @Override
    public Client addClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public List<Client> saveClient(List<Client> clients) {
        return clientRepository.saveAll(clients);
    }

    @Override
    public Client selectClientByIdWithGet(long idClient) {
        return clientRepository.findById(idClient).get();
    }
    @Override
    public List<Client> selectAllClient() {
        return clientRepository.findAll();
    }

    @Override
    public void deleteClient(Client client) {
        clientRepository.delete(client);
    }

    @Override
    public void deleteClient() {
        clientRepository.deleteAll();
    }

    @Override
    public void deleteClientById(long idClient) {
        clientRepository.deleteById(idClient);
    }

    @Override
    public long countingClient() {
        return clientRepository.count();
    }

    @Override
    public boolean verifClientById(long idClient) {
        return clientRepository.existsById(idClient);
    }

    @Override
    public Client selectClientByIdWithOrElse(long idClient) {
        Client clientTest =
                Client.builder().idClien(0).nom("gho").build();
         Client client = clientRepository.findById(idClient).orElse(clientTest);
        return client;
    }
}
