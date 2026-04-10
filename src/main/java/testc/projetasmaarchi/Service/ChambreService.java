package testc.projetasmaarchi.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import testc.projetasmaarchi.Entities.Chambre;
import testc.projetasmaarchi.Entities.TypeChambre;
import testc.projetasmaarchi.Repositories.ChambreRepository;
import java.util.List;
import java.util.Optional;

@Service
public class ChambreService implements IChambreService {

    @Autowired
    ChambreRepository chambreRepository;

    @Override
    public Chambre addChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public Chambre updateChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public void deleteChambre(Long idChambre) {
        chambreRepository.deleteById(idChambre);
    }

    @Override
    public List<Chambre> findChambre() {
        return chambreRepository.findAll();
    }

    @Override
    public Chambre findChambreById(Long idChambre) {
        Optional<Chambre> chambre = chambreRepository.findById(idChambre);
        return chambre.orElse(null);
    }

    @Override
    public List<Chambre> getChambresParBlocEtTypeJPQL(Long idBloc, TypeChambre typeC) {
        return chambreRepository.getChambresParBlocEtTypeJPQL(idBloc, typeC);
    }

    @Override
    public List<Chambre> getChambresParBlocEtTypeKeywords(Long idBloc, TypeChambre typeC) {
        return chambreRepository.findByBlocIdBlocAndTypeC(idBloc, typeC);
    }

    @Override
    public List<Chambre> getChambresParNomUniversite(String nomUniversite) {
        return chambreRepository.findChambresByUniversiteName(nomUniversite);
    }

    @Override
    public List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(String nomUniversite, TypeChambre type) {
        return chambreRepository.findChambresNonReserveesParFoyerEtType(nomUniversite, type);
    }
}