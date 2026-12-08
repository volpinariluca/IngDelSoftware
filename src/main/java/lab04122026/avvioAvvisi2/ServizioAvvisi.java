package lab04122026.avvioAvvisi2;

public abstract class ServizioAvvisi {
    private StrategiaMessaggio strategia = new Normale();

    protected abstract Canale creaCanale();

    public void setStrategia(StrategiaMessaggio strategia) {
        this.strategia = strategia;
    }

    public void pubblicaAvviso(String messaggio) {
        String testoElaborato = strategia.elabora(messaggio);
        Canale canale = creaCanale();
        // canale.invia(messaggio); // Originale: inviava il messaggio senza elaborarlo con la strategia
        canale.invia(testoElaborato);
    }
}
