package testc.projetasmaarchi.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import testc.projetasmaarchi.Entities.Bloc;
import testc.projetasmaarchi.Entities.Chambre;
import testc.projetasmaarchi.Entities.TypeChambre;
import testc.projetasmaarchi.Service.BlocService;
import testc.projetasmaarchi.Service.ChambreService;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/chambre")
public class ChambreRestController {

    @Autowired
    ChambreService chambreService;

    @GetMapping("/retrieve-all-chambres")
    public List<Chambre> getAllChambres() {
        return chambreService.findChambre();
    }

    @GetMapping("/retrieve-chambre/{chambre-id}")
    public Chambre retrieveChambre(@PathVariable("chambre-id") Long chambreId) {
        return chambreService.findChambreById(chambreId);
    }

    @PostMapping("/add-chambre")
    public Chambre addChambre(@RequestBody Chambre chambre) {
        return chambreService.addChambre(chambre);
    }

    @PutMapping("/modify-chambre")
    public Chambre modifyChambre(@RequestBody Chambre chambre) {
        return chambreService.updateChambre(chambre);
    }

    @DeleteMapping("/remove-chambre/{chambre-id}")
    public void removeChambre(@PathVariable("chambre-id") Long chambreId) {
        chambreService.deleteChambre(chambreId);
    }

    @GetMapping("/by-bloc-type-jpql/{idBloc}/{type}")
    public List<Chambre> getChambresParBlocEtTypeJPQL(@PathVariable Long idBloc,
                                                      @PathVariable TypeChambre type) {
        return chambreService.getChambresParBlocEtTypeJPQL(idBloc, type);
    }

    @GetMapping("/by-bloc-type-keywords/{idBloc}/{type}")
    public List<Chambre> getChambresParBlocEtTypeKeywords(@PathVariable Long idBloc,
                                                          @PathVariable TypeChambre type) {
        return chambreService.getChambresParBlocEtTypeKeywords(idBloc, type);
    }

    @GetMapping("/by-universite/{nomUniversite}")
    public List<Chambre> getChambresParUniversite(@PathVariable String nomUniversite) {
        return chambreService.getChambresParNomUniversite(nomUniversite);
    }

    @GetMapping("/non-reservees/{nomUniversite}/{type}")
    public List<Chambre> getChambresNonReservees(@PathVariable String nomUniversite,
                                                 @PathVariable TypeChambre type) {
        return chambreService.getChambresNonReserveParNomUniversiteEtTypeChambre(nomUniversite, type);
    }
    @Autowired
    private BlocService blocService;

    @PutMapping("/affecter-bloc/{idChambre}/{idBloc}")
    public Chambre affecterBloc(@PathVariable Long idChambre, @PathVariable Long idBloc) {
        Chambre chambre = chambreService.findChambreById(idChambre);
        Bloc bloc = blocService.findBlocById(idBloc);
        chambre.setBloc(bloc);
        return chambreService.updateChambre(chambre);
    }
}