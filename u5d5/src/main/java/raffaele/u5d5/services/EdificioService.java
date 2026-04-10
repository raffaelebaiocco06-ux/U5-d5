package raffaele.u5d5.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import raffaele.u5d5.entities.Edificio;
import raffaele.u5d5.exeptions.NotFound;
import raffaele.u5d5.repositoris.EdificioRepository;

import java.util.List;

@Service
public class EdificioService {

    @Autowired
    private EdificioRepository edificioRepository;

    public Edificio salva(Edificio edificio) {
        return edificioRepository.save(edificio);
    }

    public List<Edificio> findAll() {
        return edificioRepository.findAll();
    }

    public Edificio findById(Long id) {
        return edificioRepository.findById(id).orElseThrow(() -> new NotFound( id + "id edificio non trovato"));
    }
}
