package raffaele.u5d5.repositoris;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import raffaele.u5d5.entities.Postazione;
import raffaele.u5d5.entities.Prenotazione;

import java.time.LocalDate;

@Repository
public interface PrenotazioneRepository extends JpaRepository<Prenotazione,Long> {

    boolean  existsByPostazioneIdAndData(Long postazioneId, LocalDate data);

    boolean existsByUtenteIdAndData(Long utenteId, LocalDate data);
}
