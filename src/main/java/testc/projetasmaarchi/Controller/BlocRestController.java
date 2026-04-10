package testc.projetasmaarchi.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import testc.projetasmaarchi.Entities.Bloc;
import testc.projetasmaarchi.Service.BlocService;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/bloc")
public class BlocRestController {

    @Autowired
    BlocService blocService;

    @GetMapping("/retrieve-all-blocs")
    public List<Bloc> getAllBlocs() {
        return blocService.findBloc();
    }

    @GetMapping("/retrieve-bloc/{bloc-id}")
    public Bloc retrieveBloc(@PathVariable("bloc-id") Long blocId) {
        return blocService.findBlocById(blocId);
    }

    @PostMapping("/add-bloc")
    public Bloc addBloc(@RequestBody Bloc bloc) {
        return blocService.addBloc(bloc);
    }

    @PutMapping("/modify-bloc")
    public Bloc modifyBloc(@RequestBody Bloc bloc) {
        return blocService.updateBloc(bloc);
    }

    @DeleteMapping("/remove-bloc/{bloc-id}")
    public void removeBloc(@PathVariable("bloc-id") Long blocId) {
        blocService.deleteBloc(blocId);
    }

    @GetMapping("/capacity-greater/{value}")
    public List<Bloc> getBlocsByCapacityGreater(@PathVariable("value") Long value) {
        return blocService.getBlocsByCapacity(value);
    }

    @GetMapping("/search/{keyword}")
    public List<Bloc> searchBlocs(@PathVariable("keyword") String keyword) {
        return blocService.searchBlocsByKeyword(keyword);
    }

    @GetMapping("/by-name-or-capacity")
    public List<Bloc> getBlocsByNameOrCapacity(@RequestParam String name,
                                               @RequestParam Long capacity) {
        return blocService.getBlocsByNameOrCapacity(name, capacity);
    }


    @PutMapping("/affecter-chambres/{idBloc}")
    public Bloc affecterChambresABloc(@RequestBody List<Long> numChambres,
                                      @PathVariable("idBloc") Long idBloc) {
        return blocService.affecterChambresABloc(numChambres, idBloc);
    }

    // Version qui accepte un seul ID
    @PutMapping("/affecter-chambre/{idBloc}/{idChambre}")
    public Bloc affecterChambreABloc(@PathVariable Long idChambre,
                                     @PathVariable Long idBloc) {
        return blocService.affecterChambresABloc(List.of(idChambre), idBloc);
    }


    @PutMapping("/affecter-foyer/{idBloc}/{idFoyer}")
    public Bloc affecterFoyer(@PathVariable Long idBloc, @PathVariable Long idFoyer) {
        return blocService.affecterFoyer(idBloc, idFoyer);
    }
}