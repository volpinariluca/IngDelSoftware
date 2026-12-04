package lab04122026.avvioAvvisi;

public class ServizioEmail extends ServizioAvvisi{
    @Override
    protected Canale creaCanale() {
        return new Email();
    }

}
