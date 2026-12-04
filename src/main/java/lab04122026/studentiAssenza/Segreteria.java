package lab04122026.studentiAssenza;

public class Segreteria extends Gestore{
    @Override
    protected boolean competente(String tipo) {
        return "iscrizione".equals(tipo);
    }

    @Override
    protected void rispondi(String messaggio) {
        System.out.println("Segreteria riceve: " + messaggio);
        System.out.println("Accedi al portale studenti.");
    }

}
