package testc.projetasmaarchi.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import testc.projetasmaarchi.Entities.Chambre;
import testc.projetasmaarchi.Entities.Reservation;
import testc.projetasmaarchi.Service.ReservationService;
import java.util.Date;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/reservation")
public class ReservationRestController {

    @Autowired
    ReservationService reservationService;

    @GetMapping("/retrieve-all-reservations")
    public List<Reservation> getAllReservations() {
        return reservationService.findAllReservations();
    }

    @GetMapping("/retrieve-reservation/{reservation-id}")
    public Reservation retrieveReservation(@PathVariable("reservation-id") String reservationId) {
        return reservationService.findReservationById(reservationId);
    }

    @PostMapping("/add-reservation")
    public Reservation addReservation(@RequestBody Reservation reservation) {
        return reservationService.addReservation(reservation);
    }

    @PutMapping("/modify-reservation")
    public Reservation modifyReservation(@RequestBody Reservation reservation) {
        return reservationService.updateReservation(reservation);
    }

    @DeleteMapping("/remove-reservation/{reservation-id}")
    public void removeReservation(@PathVariable("reservation-id") String reservationId) {
        reservationService.deleteReservation(reservationId);
    }

    @PostMapping("/ajouter/{idBloc}/{cinEtudiant}")
    public Reservation ajouterReservation(@PathVariable long idBloc,
                                          @PathVariable long cinEtudiant) {
        return reservationService.ajouterReservation(idBloc, cinEtudiant);
    }

    @DeleteMapping("/annuler/{cinEtudiant}")
    public Reservation annulerReservation(@PathVariable long cinEtudiant) {
        return reservationService.annulerReservation(cinEtudiant);
    }

    @GetMapping("/by-annee-universite/{annee}/{nomUniversite}")
    public List<Reservation> getReservationsParAnneeUniversitaire(
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") Date annee,
            @PathVariable String nomUniversite) {
        return reservationService.getReservationParAnneeUniversitaireEtNomUniversite(annee, nomUniversite);
    }

    @GetMapping("/chambres-non-reservees")
    public List<Chambre> getChambresNonReservees() {
        return reservationService.getChambresNonReserveesAnneeCourante();
    }
}