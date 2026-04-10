package testc.projetasmaarchi.Service;

import testc.projetasmaarchi.Entities.Bloc;
import java.util.List;

public interface IBlocService {
    Bloc addBloc(Bloc bloc);
    Bloc updateBloc(Bloc bloc);
    void deleteBloc(Long idBloc);
    List<Bloc> findBloc();
    Bloc findBlocById(Long idBloc);
    List<Bloc> getBlocsByCapacity(Long minCapacity);
    List<Bloc> searchBlocsByKeyword(String keyword);
    List<Bloc> getBlocsByNameOrCapacity(String name, Long capacity);
    Bloc affecterChambresABloc(List<Long> numChambre, long idBloc);
}