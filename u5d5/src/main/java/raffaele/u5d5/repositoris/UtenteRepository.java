package raffaele.u5d5.repositoris;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import raffaele.u5d5.entities.Utente;

import java.util.List;
import java.util.Optional;

@Repository
public interface UtenteRepository extends JpaRepository<Utente, Long> {
   Optional<Utente> findByUsername(String username);
}
