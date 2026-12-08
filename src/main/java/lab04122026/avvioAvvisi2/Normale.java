package lab04122026.avvioAvvisi2;

public class Normale implements StrategiaMessaggio {
    @Override
    public String elabora(String messaggio) {
        return messaggio;
    }
}
