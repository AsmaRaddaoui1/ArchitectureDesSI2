package testc.projetasmaarchi.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import testc.projetasmaarchi.Entities.Universite;
import testc.projetasmaarchi.Service.UniversiteService;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/universite")
public class UniversiteRestController {

    @Autowired
    UniversiteService universiteService;

    @GetMapping("/retrieve-all-universites")
    public List<Universite> getAllUniversites() {
        return universiteService.findAllUniversites();
    }

    @GetMapping("/retrieve-universite/{universite-id}")
    public Universite retrieveUniversite(@PathVariable("universite-id") Long universiteId) {
        return universiteService.findUniversiteById(universiteId);
    }

    @PostMapping("/add-universite")
    public Universite addUniversite(@RequestBody Universite universite) {
        return universiteService.addUniversite(universite);
    }

    @PutMapping("/modify-universite")
    public Universite modifyUniversite(@RequestBody Universite universite) {
        return universiteService.updateUniversite(universite);
    }

    @DeleteMapping("/remove-universite/{universite-id}")
    public void removeUniversite(@PathVariable("universite-id") Long universiteId) {
        universiteService.deleteUniversite(universiteId);
    }

    @GetMapping("/by-name/{nomUniversite}")
    public Universite getUniversiteByName(@PathVariable String nomUniversite) {
        return universiteService.findByNomUniversite(nomUniversite);
    }
}