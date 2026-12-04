package lab04122026.avvisi;

public class Main {
    public static void main(String[] args) {
        Studente annaLaura = new Studente("annaLaura");
        Studente luca = new Studente("luca");

        Corso corso = new Corso();

        corso.aggiungiOsservatore(annaLaura);
        corso.aggiungiOsservatore(luca);
        corso.pubblicaAvviso("Lezione alle 10");
        corso.rimuoviOsservatore(luca);
        corso.pubblicaAvviso("Le slides sono disponibili");

    }
}
