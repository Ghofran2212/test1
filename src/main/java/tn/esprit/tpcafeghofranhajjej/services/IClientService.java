package tn.esprit.tpcafeghofranhajjej.services;

import tn.esprit.tpcafeghofranhajjej.entities.CarteFidelite;
import tn.esprit.tpcafeghofranhajjej.entities.Client;

import java.util.List;

public interface IClientService {
    Client addClient(Client client);
    List<Client> saveClient(List<Client>   clients);
    Client selectClientByIdWithGet(long idClient);
    List<Client> selectAllClient();
    void deleteClient(Client client);
    void deleteClient();
    void deleteClientById(long idClient);
    long countingClient();
    boolean verifClientById(long idClient);
    Client selectClientByIdWithOrElse(long idClient);

}
