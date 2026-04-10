package testc.projetasmaarchi.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import testc.projetasmaarchi.Entities.Chambre;
import testc.projetasmaarchi.Entities.TypeChambre;
import java.util.List;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long> {
    // Solution 1: JPQL
    @Query("SELECT c FROM Chambre c WHERE c.bloc.idBloc = :idBloc AND c.typeC = :typeC")
    List<Chambre> getChambresParBlocEtTypeJPQL(@Param("idBloc") Long idBloc, @Param("typeC") TypeChambre typeC);

    // Solution 2: Derived Query (Keywords)
    List<Chambre> findByBlocIdBlocAndTypeC(Long idBloc, TypeChambre typeC);

    // Récupérer les chambres par université
    @Query("SELECT c FROM Chambre c WHERE c.bloc.foyer.universite.nomUniversite = :nomUniversite")
    List<Chambre> findChambresByUniversiteName(@Param("nomUniversite") String nomUniversite);

    // Récupérer les chambres non réservées par foyer et type
    @Query("SELECT c FROM Chambre c WHERE c.bloc.foyer.nomFoyer = :nomFoyer " +
            "AND c.typeC = :typeC " +
            "AND NOT EXISTS (SELECT r FROM Reservation r WHERE r.chambre = c AND r.estValide = true " +
            "AND YEAR(r.anneeUniversitaire) = YEAR(CURRENT_DATE))")
    List<Chambre> findChambresNonReserveesParFoyerEtType(@Param("nomFoyer") String nomFoyer,
                                                         @Param("typeC") TypeChambre typeC);
}