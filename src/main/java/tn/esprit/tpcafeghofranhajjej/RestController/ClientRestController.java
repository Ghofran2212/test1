package tn.esprit.tpcafeghofranhajjej.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpcafeghofranhajjej.entities.Client;
import tn.esprit.tpcafeghofranhajjej.services.IClientService;

import java.util.List;
@Tag(name = "Client")
@AllArgsConstructor
@RestController
@RequestMapping("/clients")
public class ClientRestController {

    private IClientService clientService;

    @PostMapping
    public Client addClient(@RequestBody Client client) {
        return clientService.addClient(client);
    }

    @GetMapping("selectById/{id}")
    public Client findById(@PathVariable long id) {
        return clientService.selectClientByIdWithGet(id);
    }

    @GetMapping("selectByID")
    public Client findById2(@RequestParam long idClient) {
        return clientService.selectClientByIdWithOrElse(idClient);
    }

    @GetMapping
    public List<Client> findAll() {
        return clientService.selectAllClient();
    }

    @DeleteMapping("deleteById/{id}")
    public void deleteClientById(@PathVariable long id) {
        clientService.deleteClientById(id);
    }

    @DeleteMapping("deleteById")
    public void deleteById2(@RequestParam long idClient) {
        clientService.deleteClientById(idClient);
    }

    @DeleteMapping(value = "/ad", consumes = "application/json")
    public void deleteClient(@RequestBody Client client) {
        clientService.deleteClient(client);
    }

    @PutMapping("count")
    public Long count() {
        return clientService.countingClient();
    }

    @PutMapping("verif/{id}")
    public boolean verif(@PathVariable long id) {
        return clientService.verifClientById(id);
    }

    @PutMapping("saveClient")
    public void saveAll(@RequestBody List<Client> clients) {
        clientService.saveClient(clients);
    }
}
