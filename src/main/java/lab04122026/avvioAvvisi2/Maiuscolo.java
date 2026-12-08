package lab04122026.avvioAvvisi2;

public class Maiuscolo implements StrategiaMessaggio {
    @Override
    public String elabora(String messaggio) {
        return messaggio.toUpperCase();
    }
}
