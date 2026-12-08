package lab04122026.avvioAvvisi2;

// public class ServizioSMS extends ServizioAvvisi implements StrategyServizio { // Originale: implementava StrategyServizio con creaCanale() protected (errore di visibilità e pattern errato)
public class ServizioSMS extends ServizioAvvisi {
    @Override
    protected Canale creaCanale() {
        return new SMS();
    }
}
