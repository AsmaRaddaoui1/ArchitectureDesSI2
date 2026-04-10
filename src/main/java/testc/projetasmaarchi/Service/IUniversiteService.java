package testc.projetasmaarchi.Service;

import testc.projetasmaarchi.Entities.Universite;
import java.util.List;

public interface IUniversiteService {
    Universite addUniversite(Universite universite);
    Universite updateUniversite(Universite universite);
    void deleteUniversite(Long IdUniversite);
    List<Universite> findAllUniversites();
    Universite findUniversiteById(Long idUniversite);
    Universite findByNomUniversite(String nomUniversite);
}