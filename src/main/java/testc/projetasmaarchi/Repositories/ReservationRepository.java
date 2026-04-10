package testc.projetasmaarchi.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import testc.projetasmaarchi.Entities.Chambre;
import testc.projetasmaarchi.Entities.Reservation;
import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface ReservationRepository extends JpaRepository<Reservation, String> {
    // Récupérer les réservations par année universitaire et université
    @Query("SELECT r FROM Reservation r WHERE r.anneeUniversitaire = :annee " +
            "AND r.chambre.bloc.foyer.universite.nomUniversite = :nomUniversite")
    List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(
            @Param("annee") Date anneeUniversite,
            @Param("nomUniversite") String nomUniversite
    );

    // Vérifier si un étudiant a une réservation valide l'année courante
    @Query("SELECT r FROM Reservation r WHERE r.etudiant.cin = :cinEtudiant " +
            "AND r.estValide = true AND YEAR(r.anneeUniversitaire) = YEAR(CURRENT_DATE)")
    Optional<Reservation> findValidReservationByCin(@Param("cinEtudiant") Long cinEtudiant);

    // Récupérer les chambres non réservées pour l'année courante
    @Query("SELECT DISTINCT c FROM Chambre c WHERE NOT EXISTS " +
            "(SELECT r FROM Reservation r WHERE r.chambre = c AND r.estValide = true " +
            "AND YEAR(r.anneeUniversitaire) = YEAR(CURRENT_DATE))")
    List<Chambre> findChambresNonReserveesAnneeCourante();
}