package testc.projetasmaarchi.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import testc.projetasmaarchi.Entities.Foyer;
import testc.projetasmaarchi.Entities.Universite;
import testc.projetasmaarchi.Repositories.FoyerRepository;
import testc.projetasmaarchi.Repositories.UniversiteRepository;
import java.util.List;
import java.util.Optional;

@Service
public class FoyerService implements IFoyerService {

    @Autowired
    private FoyerRepository foyerRepository;

    @Autowired
    private UniversiteRepository universiteRepository;

    @Override
    public Foyer addFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    @Override
    public Foyer updateFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    @Override
    public void deleteFoyer(Long idFoyer) {
        foyerRepository.deleteById(idFoyer);
    }

    @Override
    public List<Foyer> findAllFoyer() {
        return foyerRepository.findAll();
    }

    @Override
    public Foyer findFoyerById(Long idFoyer) {
        Optional<Foyer> foyer = foyerRepository.findById(idFoyer);
        return foyer.orElse(null);
    }

    @Override
    public Universite affecterFoyerAUniversite(long idFoyer, String nomUniversite) {
        Optional<Foyer> foyer = foyerRepository.findById(idFoyer);
        Optional<Universite> universite = universiteRepository.findByNomUniversite(nomUniversite);

        if (foyer.isPresent() && universite.isPresent()) {
            Foyer f = foyer.get();
            Universite u = universite.get();

            f.setUniversite(u);
            u.setFoyer(f);

            foyerRepository.save(f);
            return universiteRepository.save(u);
        }
        throw new RuntimeException("Foyer ou Universite non trouvés");
    }

    @Override
    public Universite desaffecterFoyerAUniversite(long idUniversite) {
        Optional<Universite> universite = universiteRepository.findById(idUniversite);

        if (universite.isPresent()) {
            Universite u = universite.get();
            if (u.getFoyer() != null) {
                u.getFoyer().setUniversite(null);
            }
            u.setFoyer(null);
            return universiteRepository.save(u);
        }
        throw new RuntimeException("Universite non trouvée");
    }

    @Override
    public Foyer ajouterFoyerEtAffecterAUniversite(Foyer foyer, long idUniversite) {
        Optional<Universite> universite = universiteRepository.findById(idUniversite);

        if (universite.isPresent()) {
            Universite u = universite.get();
            foyer.setUniversite(u);
            u.setFoyer(foyer);

            Foyer savedFoyer = foyerRepository.save(foyer);
            universiteRepository.save(u);
            return savedFoyer;
        }
        throw new RuntimeException("Universite non trouvée");
    }
}