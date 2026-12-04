package lab04122026.avvisi2;

import lab04122026.avvisi.Corso;
import lab04122026.avvisi.Studente;

public class Main {
    public static void main(String[] args) {
        lab04122026.avvisi.Studente annaLaura = new lab04122026.avvisi.Studente("annaLaura");
        lab04122026.avvisi.Studente luca = new Studente("luca");

        lab04122026.avvisi.Corso corso = new Corso();

        corso.aggiungiOsservatore(annaLaura);
        corso.aggiungiOsservatore(luca);
        corso.pubblicaAvviso("Lezione alle 10");
        corso.rimuoviOsservatore(luca);
        corso.pubblicaAvviso("Le slides sono disponibili");

    }
}
