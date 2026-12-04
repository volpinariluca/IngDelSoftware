package lab04122026.avvioAvvisi;

public class Email implements Canale{
    public void invia(String messaggio) {
        System.out.println("EMAIL: " + messaggio);
    }
}
