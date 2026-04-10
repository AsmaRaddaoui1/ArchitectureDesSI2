package testc.projetasmaarchi.Service;

import testc.projetasmaarchi.Entities.Chambre;
import testc.projetasmaarchi.Entities.TypeChambre;
import java.util.List;

public interface IChambreService {
    Chambre addChambre(Chambre chambre);
    Chambre updateChambre(Chambre chambre);
    void deleteChambre(Long idChambre);
    List<Chambre> findChambre();
    Chambre findChambreById(Long idChambre);
    List<Chambre> getChambresParBlocEtTypeJPQL(Long idBloc, TypeChambre typeC);
    List<Chambre> getChambresParBlocEtTypeKeywords(Long idBloc, TypeChambre typeC);
    List<Chambre> getChambresParNomUniversite(String nomUniversite);
    List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(String nomUniversite, TypeChambre type);
}