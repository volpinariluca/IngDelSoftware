package lab04122026.avvioAvvisi2;

public class Main {
    public static void main(String[] args) {
        // Codice originale (errato):
        // ServizioEmail servizioEmail = new ServizioEmail();
        // ServizioSMS servizioSMS = new ServizioSMS();
        // StrategyServizio strategy = new ServizioEmail(); // Errore: ServizioEmail non implementava StrategyServizio e Strategy riguardava il testo, non il canale
        // servizioSMS.creaCanale();
        // servizioEmail.creaCanale();
        // servizioSMS.pubblicaAvviso("Domani Lezione alle 10");
        // servizioEmail.pubblicaAvviso("Domani Lezione alle 10");

        ServizioAvvisi email = new ServizioEmail();

        email.pubblicaAvviso("Domani lezione alle 10");

        email.setStrategia(new Maiuscolo());
        email.pubblicaAvviso("Domani lezione alle 10");
    }
}
