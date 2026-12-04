package lab04122026.studentiAssenza;


public abstract class Gestore {
    private Gestore successivo;

    public void setSuccessivo(Gestore successivo) {
        this.successivo = successivo;
    }

    public void gestisci(String tipo, String messaggio) {
        if (competente(tipo)) {
            rispondi(messaggio);
        } else if (successivo != null) {
            successivo.gestisci(tipo, messaggio);
        } else {
            System.out.println("Richiesta non gestita");
        }
    }

    protected abstract boolean competente(String tipo);
    protected abstract void rispondi(String messaggio);
}

