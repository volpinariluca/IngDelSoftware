package lab04122026.avvioAvvisi2;

public class ServizioSMS extends ServizioAvvisi implements StrategyServizio{
    @Override
    protected Canale creaCanale() {
        return new SMS();
    }
}
