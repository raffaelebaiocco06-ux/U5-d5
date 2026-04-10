package raffaele.u5d5.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import raffaele.u5d5.entities.Utente;
import raffaele.u5d5.exeptions.NotFound;
import raffaele.u5d5.repositoris.UtenteRepository;
import java.util.List;

@Service
public class UtenteService {

    private final UtenteRepository utenteRepository;

    @Autowired
    public UtenteService(UtenteRepository utenteRepository){
        this.utenteRepository = utenteRepository;
    }

    public List<Utente> findAll(){
        return this.utenteRepository.findAll();
    }

    public Utente salva(Utente utente){
        return this.utenteRepository.save(utente);
    }

    public Utente findById(Long id) {
        return utenteRepository.findById(id).orElseThrow(() -> new NotFound(id + "id non trovato"));
    }

    public Utente findByUsername(String username) {
        return utenteRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("Utente con username " + username + " non trovato"));
    }
}