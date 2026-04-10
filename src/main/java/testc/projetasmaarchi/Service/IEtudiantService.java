package testc.projetasmaarchi.Service;

import testc.projetasmaarchi.Entities.Etudiant;
import java.util.List;

public interface IEtudiantService {
    Etudiant addEtudiant(Etudiant etudiant);
    Etudiant updateEtudiant(Etudiant etudiant);
    void deleteEtudiant(Long idEtudiant);
    List<Etudiant> findAllEtudiants();
    Etudiant findEtudiantById(Long idEtudiant);
    List<Etudiant> addEtudiants(List<Etudiant> etudiants);
}