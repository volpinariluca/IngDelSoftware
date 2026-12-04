package lab04122026.avvioAvvisi2;

public class ServizioSMS extends ServizioAvvisi {
    @Override
    protected Canale creaCanale() {
        return new SMS();
    }
}
