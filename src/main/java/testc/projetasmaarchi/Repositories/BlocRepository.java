package testc.projetasmaarchi.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import testc.projetasmaarchi.Entities.Bloc;
import java.util.List;
import java.util.Optional;

@Repository
public interface BlocRepository extends JpaRepository<Bloc, Long> {
    List<Bloc> findByCapaciteBlocGreaterThan(Long capaciteBloc);
    List<Bloc> findByNomBlocContaining(String keyword);
    List<Bloc> findByNomBlocOrCapaciteBloc(String nomBloc, Long capaciteBloc);

    @Query("SELECT b FROM Bloc b WHERE b.nomBloc = :nomBloc")
    Optional<Bloc> findByNomBloc(@Param("nomBloc") String nomBloc);
}