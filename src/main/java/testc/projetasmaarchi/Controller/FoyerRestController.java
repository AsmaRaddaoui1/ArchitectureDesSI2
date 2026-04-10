package testc.projetasmaarchi.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import testc.projetasmaarchi.Entities.Foyer;
import testc.projetasmaarchi.Entities.Universite;
import testc.projetasmaarchi.Service.FoyerService;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/foyer")
public class FoyerRestController {

    @Autowired
    FoyerService foyerService;

    @GetMapping("/retrieve-all-foyers")
    public List<Foyer> getAllFoyers() {
        return foyerService.findAllFoyer();
    }

    @GetMapping("/retrieve-foyer/{foyer-id}")
    public Foyer retrieveFoyer(@PathVariable("foyer-id") Long foyerId) {
        return foyerService.findFoyerById(foyerId);
    }

    @PostMapping("/add-foyer")
    public Foyer addFoyer(@RequestBody Foyer foyer) {
        return foyerService.addFoyer(foyer);
    }

    @PutMapping("/modify-foyer")
    public Foyer modifyFoyer(@RequestBody Foyer foyer) {
        return foyerService.updateFoyer(foyer);
    }

    @DeleteMapping("/remove-foyer/{foyer-id}")
    public void removeFoyer(@PathVariable("foyer-id") Long foyerId) {
        foyerService.deleteFoyer(foyerId);
    }



    @PutMapping("/desaffecter/{idUniversite}")
    public Universite desaffecterFoyerAUniversite(@PathVariable long idUniversite) {
        return foyerService.desaffecterFoyerAUniversite(idUniversite);
    }

    @PostMapping("/ajouter-et-affecter/{idUniversite}")
    public Foyer ajouterFoyerEtAffecterAUniversite(@RequestBody Foyer foyer,
                                                   @PathVariable long idUniversite) {
        return foyerService.ajouterFoyerEtAffecterAUniversite(foyer, idUniversite);
    }

    @PutMapping("/affecter/{idFoyer}/{nomUniversite}")
    public Universite affecterFoyerAUniversite(@PathVariable long idFoyer,
                                               @PathVariable String nomUniversite) {
        return foyerService.affecterFoyerAUniversite(idFoyer, nomUniversite);
    }

}