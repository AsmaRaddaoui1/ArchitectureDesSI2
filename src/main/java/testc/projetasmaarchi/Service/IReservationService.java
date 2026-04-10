package testc.projetasmaarchi.Service;

import testc.projetasmaarchi.Entities.Chambre;
import testc.projetasmaarchi.Entities.Reservation;
import java.util.Date;
import java.util.List;

public interface IReservationService {
    Reservation addReservation(Reservation reservation);
    Reservation updateReservation(Reservation reservation);
    void deleteReservation(String IdReservation);
    List<Reservation> findAllReservations();
    Reservation findReservationById(String idReservation);
    Reservation ajouterReservation(long idBloc, long cinEtudiant);
    Reservation annulerReservation(long cinEtudiant);
    List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(Date anneeUniversite, String nomUniversite);
    List<Chambre> getChambresNonReserveesAnneeCourante();
}