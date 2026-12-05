package lab04122026.avvioAvvisi2;

public class Main {
    public static void main(String[] args) {
        ServizioEmail servizioEmail = new ServizioEmail();
        ServizioSMS servizioSMS = new ServizioSMS();

        StrategyServizio strategy = new ServizioEmail();

        servizioSMS.creaCanale();
        servizioEmail.creaCanale();

        servizioSMS.pubblicaAvviso("Domani Lezione alle 10");
        servizioEmail.pubblicaAvviso("Domani Lezione alle 10");
    }
}
