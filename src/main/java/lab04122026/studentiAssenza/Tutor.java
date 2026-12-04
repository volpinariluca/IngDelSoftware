package lab04122026.studentiAssenza;

public class Tutor extends Gestore{
    @Override
    protected boolean competente(String tipo) {
        return "orario".equals(tipo);
    }

    @Override
    protected void rispondi(String messaggio) {
        System.out.println("Tutor riceve: " + messaggio);
        System.out.println("Consulta l'orario sul sito.");
    }


}
