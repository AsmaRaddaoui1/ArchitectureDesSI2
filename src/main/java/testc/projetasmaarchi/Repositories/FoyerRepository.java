package testc.projetasmaarchi.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import testc.projetasmaarchi.Entities.Foyer;

public interface FoyerRepository extends JpaRepository<Foyer, Long> {
}