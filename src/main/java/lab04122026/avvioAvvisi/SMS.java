package lab04122026.avvioAvvisi;

public class SMS implements Canale{
    public void invia(String messaggio) {
        System.out.println("SMS: " + messaggio);
    }
}
