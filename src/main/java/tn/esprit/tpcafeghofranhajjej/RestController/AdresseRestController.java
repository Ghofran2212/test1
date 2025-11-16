package tn.esprit.tpcafeghofranhajjej.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpcafeghofranhajjej.DTO.AdresseRequest;
import tn.esprit.tpcafeghofranhajjej.DTO.AdresseResponse;
import tn.esprit.tpcafeghofranhajjej.entities.Adresse;
import tn.esprit.tpcafeghofranhajjej.reposotires.AdresseRepository;
import tn.esprit.tpcafeghofranhajjej.services.AdresseServiceImpl;
import tn.esprit.tpcafeghofranhajjej.services.IAdresseService;

import java.util.List;
@Tag(name = "Adresse")
@AllArgsConstructor
@RestController
@RequestMapping("/adresses")
public class AdresseRestController {

    private IAdresseService adresseService;


    @PostMapping("")
    public AdresseResponse addAdresse(@RequestBody AdresseRequest adresseRequest) {
        return adresseService.addAdresse(adresseRequest);
    }

    @GetMapping("selectById/{id}")
    public AdresseResponse findById(@PathVariable long idAdresse) {
        return adresseService.selectAdresseByIdWithGet(idAdresse);

    }
    @GetMapping("selectByid")
    public AdresseResponse selectAdresseByIdWithOrElse(long idAdresse){
        return adresseService.selectAdresseByIdWithOrElse(idAdresse);
    }
    @GetMapping
    public List<AdresseResponse> findAll() {
        return adresseService.selectAllAdresses();
    }
    @DeleteMapping("deleteById/{id}")
    public void deleteAdresseById(@PathVariable long idAdresse) {
        adresseService.deleteAdresseeById(idAdresse);
    }
    @DeleteMapping("deleteById")
    public void deleteById2(@RequestParam long idAdresse){
        adresseService.deleteAdresseeById(idAdresse);
    }
    @DeleteMapping(value = "/ad", consumes = "application/json")
    public void deleteAdresse(@RequestBody Adresse adresse){
        adresseService.deleteAdresse(adresse);
    }
    @PutMapping("count")
    public Long count(){
        return adresseService.countingAdresse();
    }

    @PutMapping("verif/{id}")
    public boolean verif(@PathVariable long id){
        return adresseService.verifAdresseById(id);
    }
    @PutMapping("saveall")
    public void saveAll(@RequestBody List<Adresse> adresses){
        adresseService.selectAllAdresses();
    }

}



