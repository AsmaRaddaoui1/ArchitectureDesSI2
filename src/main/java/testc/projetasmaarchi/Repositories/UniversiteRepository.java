package testc.projetasmaarchi.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import testc.projetasmaarchi.Entities.Universite;
import java.util.Optional;

@Repository
public interface UniversiteRepository extends JpaRepository<Universite, Long> {
    @Query("SELECT u FROM Universite u WHERE u.nomUniversite = :nomUniversite")
    Optional<Universite> findByNomUniversite(@Param("nomUniversite") String nomUniversite);
}