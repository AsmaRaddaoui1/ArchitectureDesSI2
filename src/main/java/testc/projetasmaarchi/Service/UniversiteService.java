package testc.projetasmaarchi.Service;

import org.springframework.stereotype.Service;
import testc.projetasmaarchi.Entities.Universite;
import testc.projetasmaarchi.Repositories.UniversiteRepository;
import java.util.List;
import java.util.Optional;

@Service
public class UniversiteService implements IUniversiteService {

    private final UniversiteRepository universiteRepository;

    public UniversiteService(UniversiteRepository universiteRepository) {
        this.universiteRepository = universiteRepository;
    }

    @Override
    public Universite addUniversite(Universite universite) {
        return universiteRepository.save(universite);
    }

    @Override
    public Universite updateUniversite(Universite universite) {
        return universiteRepository.save(universite);
    }

    @Override
    public void deleteUniversite(Long idUniversite) {
        universiteRepository.deleteById(idUniversite);
    }

    @Override
    public List<Universite> findAllUniversites() {
        return universiteRepository.findAll();
    }

    @Override
    public Universite findUniversiteById(Long idUniversite) {
        Optional<Universite> universite = universiteRepository.findById(idUniversite);
        return universite.orElse(null);
    }

    @Override
    public Universite findByNomUniversite(String nomUniversite) {
        return universiteRepository.findByNomUniversite(nomUniversite).orElse(null);
    }
}