package lab04122026.avvioAvvisi;

public abstract class ServizioAvvisi{
    protected abstract Canale creaCanale();

    public void pubblicaAvviso(String messaggio) {
        Canale canale = creaCanale();
        canale.invia(messaggio);
    }

}
