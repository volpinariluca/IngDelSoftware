package lab04122026.avvisi2;

import java.util.ArrayList;
import java.util.List;

public class Corso {
    private final List<Observer> osservatori = new ArrayList<>();

    public void aggiungiOsservatore(Observer osservatore) {
        osservatori.add(osservatore);
    }

    public void rimuoviOsservatore(Observer osservatore) {
        osservatori.remove(osservatore);
    }

    public void pubblicaAvviso(String messaggio) {
        for (Observer osservatore : osservatori) {
            osservatore.aggiorna(messaggio);
        }
    }
}

