package lab04122026.studentiAssenza;

public class Docente extends Gestore{
    @Override
    protected boolean competente(String tipo) {
        return "didattica".equals(tipo);
    }

    @Override
    protected void rispondi(String messaggio) {
        System.out.println("Docente riceve: " + messaggio);
        System.out.println("Ne parliamo al ricevimento.");
    }

}
