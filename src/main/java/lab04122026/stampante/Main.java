package lab04122026.stampante;

public class Main {
    public static void main(String[] args) {

        StampanteAdapter stampanteAdapter = new StampanteAdapter(new VecchiaStampante());

        stampanteAdapter.stampa("Domani Lezione alle 10");

    }


}
