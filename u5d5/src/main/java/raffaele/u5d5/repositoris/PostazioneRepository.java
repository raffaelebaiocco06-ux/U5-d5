package raffaele.u5d5.repositoris;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import raffaele.u5d5.entities.Postazione;
import raffaele.u5d5.enumm.Tipopostazione;

import java.util.List;

@Repository
public interface PostazioneRepository extends JpaRepository<Postazione,Long> {
    List<Postazione> findByTipopostazioneAndEdificio_Citta(Tipopostazione tipopostazione, String citta);
}
