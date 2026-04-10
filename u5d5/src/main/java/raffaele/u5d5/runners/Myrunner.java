package raffaele.u5d5.runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import raffaele.u5d5.entities.Postazione;
import raffaele.u5d5.entities.Prenotazione;
import raffaele.u5d5.entities.Utente;
import raffaele.u5d5.enumm.Tipopostazione;
import raffaele.u5d5.services.EdificioService;
import raffaele.u5d5.services.PostazioneService;
import raffaele.u5d5.services.PrenotazioneService;
import raffaele.u5d5.services.UtenteService;
import raffaele.u5d5.entities.Edificio;

import java.time.LocalDate;
import java.util.List;

@Component
public class Myrunner implements CommandLineRunner {

    private final  PrenotazioneService prenotazioneService;
    private final  EdificioService edificioService;
    private final  PostazioneService postazioneService;
    private final UtenteService utenteService;


@Autowired
    public Myrunner(PrenotazioneService prenotazioneService, EdificioService edificioService, PostazioneService postazioneService, UtenteService utenteService) {
        this.prenotazioneService = prenotazioneService;
        this.edificioService = edificioService;
        this.postazioneService = postazioneService;
        this.utenteService = utenteService;
    }

    @Override
    public void run(String... args) throws Exception {


        Edificio edificio1 = new Edificio();
        edificio1.setNome("Palazzo della Corgna");
        edificio1.setIndirizzo("Via Roma 10");
        edificio1.setCitta("Roma");
        edificio1 = edificioService.salva(edificio1);

        Edificio edificio2 = new Edificio();
        edificio2.setNome("Universita");
        edificio2.setIndirizzo("Corso Milano 25");
        edificio2.setCitta("Milano");
        edificio2 = edificioService.salva(edificio2);

        Utente utente1 = new Utente();
        utente1.setUsername("mFred");
        utente1.setNomeCompleto("Mauro Ferd");
        utente1.setEmail("mauro.ferd@email.com");
        utente1 = utenteService.salva(utente1);

        Utente utente2 = new Utente();
        utente2.setUsername("ABest");
        utente2.setNomeCompleto("Ajeje Brazorf");
        utente2.setEmail("ajeje.brazorf@email.com");
        utente2 = utenteService.salva(utente2);

        Postazione postazione1 = new Postazione();
        postazione1.setDescrizione("Posta 7");
        postazione1.setNmaxoccupanti(1);
        postazione1.setTipopostazione(Tipopostazione.PRIVATO);
        postazione1.setEdificio(edificio1);
        postazione1 = postazioneService.salva(postazione1);

        Postazione postazione2 = new Postazione();
        postazione2.setDescrizione("Uffico 2");
        postazione2.setNmaxoccupanti(8);
        postazione2.setTipopostazione(Tipopostazione.OPENSPACE);
        postazione2.setEdificio(edificio2);
        postazione2 = postazioneService.salva(postazione2);

        Postazione postazione3 = new Postazione();
        postazione3.setDescrizione("Sala 8");
        postazione3.setNmaxoccupanti(12);
        postazione3.setTipopostazione(Tipopostazione.SALA_RIUNIONI);
        postazione3.setEdificio(edificio2);
        postazione3 = postazioneService.salva(postazione3);

/*
        System.out.println(edificio1);
        System.out.println(edificio2);
        System.out.println(utente1);
        System.out.println(utente2);
        System.out.println(postazione1);
        System.out.println(postazione2);
        System.out.println(postazione3);
*/
        List<Postazione> risultati = postazioneService.cercaPerTipoECitta(Tipopostazione.OPENSPACE, "Milano");
        risultati.forEach(System.out::println);
        Prenotazione prenotazione1 = new Prenotazione();
        prenotazione1.setUtente(utente1);
        prenotazione1.setPostazione(postazione2);
        prenotazione1.setData(LocalDate.of(2026, 4, 15));

        try {
            Prenotazione salvata = prenotazioneService.salva(prenotazione1);
            System.out.println(" P salvata " + salvata);
        } catch (RuntimeException e) {
            System.out.println("errore " + e.getMessage());
        }

        Prenotazione prenotazione2 = new Prenotazione();
        prenotazione2.setUtente(utente2);
        prenotazione2.setPostazione(postazione2);
        prenotazione2.setData(LocalDate.of(2026, 4, 15));

        try {
            Prenotazione salvata = prenotazioneService.salva(prenotazione2);
            System.out.println("P salvata " + salvata);
        } catch (RuntimeException e) {
            System.out.println("errore" + e.getMessage());
        }
        Prenotazione prenotazione3 = new Prenotazione();
        prenotazione3.setUtente(utente1);
        prenotazione3.setPostazione(postazione3);
        prenotazione3.setData(LocalDate.of(2026, 4, 15));

        try {
            Prenotazione salvata = prenotazioneService.salva(prenotazione3);
            System.out.println("P salvata " + salvata);
        } catch (RuntimeException e) {
            System.out.println("errore " + e.getMessage());
        }
        //faccio stampare tutte le pronotazioni
        prenotazioneService.findAll().forEach(System.out::println);

    }
}
