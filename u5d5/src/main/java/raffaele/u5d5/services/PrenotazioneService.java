package raffaele.u5d5.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import raffaele.u5d5.entities.Prenotazione;
import raffaele.u5d5.exeptions.NotFound;
import raffaele.u5d5.repositoris.PostazioneRepository;
import raffaele.u5d5.repositoris.PrenotazioneRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class PrenotazioneService {

    @Autowired
    private  PrenotazioneRepository prenotazioneRepository;
    public List<Prenotazione> findAll() {
        return prenotazioneRepository.findAll();
    }

    public Prenotazione findById(Long id) {
        return prenotazioneRepository.findById(id).orElseThrow(() -> new NotFound( id+ " prenotazione non trovata"));
    }

    public void delete(Long id) {
        prenotazioneRepository.deleteById(id);
    }
    public Prenotazione salva( Prenotazione prenotazione){
        Long utenteId = prenotazione.getUtente().getId();
        Long postazioneId = prenotazione.getPostazione().getId();
        LocalDate data = prenotazione.getData();
        boolean giapresa= prenotazioneRepository.existsByPostazioneIdAndData(postazioneId,data);
        if(giapresa == true){ throw new RuntimeException("prenotazione gia presa");}
        boolean giapresadautente= prenotazioneRepository.existsByUtenteIdAndData(utenteId,data);
        if(giapresadautente == true){ throw new RuntimeException("prenotazione gia presa");}

        return prenotazioneRepository.save(prenotazione);
    }
}
