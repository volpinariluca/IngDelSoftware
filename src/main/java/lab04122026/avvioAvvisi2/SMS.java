package lab04122026.avvioAvvisi2;

public class SMS implements Canale {
    public void invia(String messaggio) {
        System.out.println("SMS: " + messaggio);
    }
}
