package testc.projetasmaarchi.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import testc.projetasmaarchi.Entities.*;
import testc.projetasmaarchi.Repositories.*;
import java.time.Year;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ReservationService implements IReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private ChambreRepository chambreRepository;

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Autowired
    private BlocRepository blocRepository;

    @Autowired
    private UniversiteRepository universiteRepository;

    @Override
    public Reservation addReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation updateReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public void deleteReservation(String idReservation) {
        reservationRepository.deleteById(idReservation);
    }

    @Override
    public List<Reservation> findAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation findReservationById(String idReservation) {
        Optional<Reservation> reservation = reservationRepository.findById(idReservation);
        return reservation.orElse(null);
    }

    @Override
    public Reservation ajouterReservation(long idBloc, long cinEtudiant) {
        Bloc bloc = blocRepository.findById(idBloc)
                .orElseThrow(() -> new RuntimeException("Bloc non trouvé"));

        Etudiant etudiant = etudiantRepository.findByCin(cinEtudiant)
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé"));

        // Vérifier si l'étudiant a déjà une réservation valide pour l'année courante
        Optional<Reservation> existingReservation = reservationRepository.findValidReservationByCin(cinEtudiant);
        if (existingReservation.isPresent()) {
            throw new RuntimeException("Cet étudiant a déjà une réservation valide pour l'année en cours");
        }

        // Trouver une chambre disponible dans le bloc
        List<Chambre> chambresDisponibles = chambreRepository.findByBlocIdBlocAndTypeC(idBloc, null)
                .stream()
                .filter(chambre -> {
                    long reservationsActuelles = chambre.getReservations().stream()
                            .filter(res -> res.isEstValide() &&
                                    res.getAnneeUniversitaire().toInstant()
                                            .atZone(java.time.ZoneId.systemDefault())
                                            .toLocalDate()
                                            .getYear() == Year.now().getValue())
                            .count();
                    return reservationsActuelles < chambre.getTypeC().getCapacite();
                })
                .collect(Collectors.toList());

        if (chambresDisponibles.isEmpty()) {
            throw new RuntimeException("Aucune chambre disponible dans ce bloc");
        }

        Chambre chambre = chambresDisponibles.get(0);

        // Créer la réservation
        Reservation reservation = new Reservation();
        String numReservation = chambre.getNumeroChambre() + "-" +
                bloc.getNomBloc() + "-" +
                Year.now().getValue();
        reservation.setIdReservation(numReservation);
        reservation.setAnneeUniversitaire(new Date());
        reservation.setEstValide(true);
        reservation.setChambre(chambre);
        reservation.setEtudiant(etudiant);

        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation annulerReservation(long cinEtudiant) {
        Reservation reservation = reservationRepository.findValidReservationByCin(cinEtudiant)
                .orElseThrow(() -> new RuntimeException("Aucune réservation valide trouvée pour cet étudiant"));

        reservation.setEstValide(false);
        reservation.setEtudiant(null);
        reservation.setChambre(null);

        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(Date anneeUniversite, String nomUniversite) {
        return reservationRepository.getReservationParAnneeUniversitaireEtNomUniversite(anneeUniversite, nomUniversite);
    }

    @Override
    public List<Chambre> getChambresNonReserveesAnneeCourante() {
        return reservationRepository.findChambresNonReserveesAnneeCourante();
    }
}