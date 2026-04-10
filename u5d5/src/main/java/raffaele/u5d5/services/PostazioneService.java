package raffaele.u5d5.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import raffaele.u5d5.entities.Postazione;
import raffaele.u5d5.enumm.Tipopostazione;
import raffaele.u5d5.exeptions.NotFound;
import raffaele.u5d5.repositoris.PostazioneRepository;

import java.util.List;

@Service
public class PostazioneService {

    @Autowired
    private PostazioneRepository postazioneRepository;

    public Postazione salva(Postazione postazione) {
        return postazioneRepository.save(postazione);
    }

    public List<Postazione> findAll() {
        return postazioneRepository.findAll();
    }

    public Postazione findById(Long id) {
        return postazioneRepository.findById(id).orElseThrow(() -> new NotFound( id + " postazione non trovata"));
    }
    public List<Postazione> cercaPerTipoECitta(Tipopostazione tipopostazione, String citta) {
        return postazioneRepository.findByTipopostazioneAndEdificio_Citta(tipopostazione, citta);
    }
}