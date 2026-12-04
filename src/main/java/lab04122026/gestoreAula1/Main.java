package lab04122026.gestoreAula1;

public class Main {
    public static void main(String[] args) {
        Proiettore proiettore = new Proiettore();
        ImpiantoAudio audio = new ImpiantoAudio();
        Luci luci = new Luci();
        GestoreAula gest = new GestoreAula(audio,luci,proiettore);

        /*
        // Inizio della lezione
        proiettore.accendi();
        audio.accendi();
        luci.impostaIntensita(50);



        // Fine della lezione
        proiettore.spegni();
        audio.spegni();
        luci.impostaIntensita(100);
        * */

        gest.avviaLezione();
        gest.terminaLezione();
    }

}
