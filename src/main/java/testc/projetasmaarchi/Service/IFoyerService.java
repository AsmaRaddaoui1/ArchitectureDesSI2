package testc.projetasmaarchi.Service;

import testc.projetasmaarchi.Entities.Foyer;
import testc.projetasmaarchi.Entities.Universite;
import java.util.List;

public interface IFoyerService {
    Foyer addFoyer(Foyer foyer);
    Foyer updateFoyer(Foyer foyer);
    void deleteFoyer(Long IdFoyer);
    List<Foyer> findAllFoyer();
    Foyer findFoyerById(Long idFoyer);
    Universite affecterFoyerAUniversite(long idFoyer, String nomUniversite);
    Universite desaffecterFoyerAUniversite(long idUniversite);
    Foyer ajouterFoyerEtAffecterAUniversite(Foyer foyer, long idUniversite);
}