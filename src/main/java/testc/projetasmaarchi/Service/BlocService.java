package testc.projetasmaarchi.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import testc.projetasmaarchi.Entities.Bloc;
import testc.projetasmaarchi.Entities.Chambre;
import testc.projetasmaarchi.Entities.Foyer;
import testc.projetasmaarchi.Repositories.BlocRepository;
import testc.projetasmaarchi.Repositories.ChambreRepository;
import testc.projetasmaarchi.Repositories.FoyerRepository;

import java.util.List;
import java.util.Optional;

@Service
public class BlocService implements IBlocService {

    @Autowired
    BlocRepository blocRepository;
    @Autowired
    private FoyerRepository foyerRepository;

    @Autowired
    ChambreRepository chambreRepository;

    @Override
    public Bloc addBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public Bloc updateBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public void deleteBloc(Long idBloc) {
        blocRepository.deleteById(idBloc);
    }

    @Override
    public List<Bloc> findBloc() {
        return blocRepository.findAll();
    }

    @Override
    public Bloc findBlocById(Long idBloc) {
        return blocRepository.findById(idBloc).orElse(null);
    }

    @Override
    public List<Bloc> getBlocsByCapacity(Long minCapacity) {
        return blocRepository.findByCapaciteBlocGreaterThan(minCapacity);
    }

    @Override
    public List<Bloc> searchBlocsByKeyword(String keyword) {
        return blocRepository.findByNomBlocContaining(keyword);
    }

    @Override
    public List<Bloc> getBlocsByNameOrCapacity(String name, Long capacity) {
        return blocRepository.findByNomBlocOrCapaciteBloc(name, capacity);
    }

    @Override
    public Bloc affecterChambresABloc(List<Long> numChambre, long idBloc) {
        Optional<Bloc> blocOpt = blocRepository.findById(idBloc);
        if (blocOpt.isPresent()) {
            Bloc bloc = blocOpt.get();
            List<Chambre> chambres = chambreRepository.findAllById(numChambre);
            for (Chambre chambre : chambres) {
                chambre.setBloc(bloc);
            }
            chambreRepository.saveAll(chambres);
            return bloc;
        }
        throw new RuntimeException("Bloc non trouvé avec id: " + idBloc);
    }

    public Bloc affecterFoyer(Long idBloc, Long idFoyer) {
        Bloc bloc = blocRepository.findById(idBloc).orElseThrow();
        Foyer foyer = foyerRepository.findById(idFoyer).orElseThrow();
        bloc.setFoyer(foyer);
        return blocRepository.save(bloc);
    }
}