package lab04122026.stampante;

public class StampanteAdapter implements Stampante{
    private final VecchiaStampante stampante;

    public StampanteAdapter(VecchiaStampante stampante) {
        this.stampante = stampante;
    }

    @Override
    public void stampa(String testo) {
        stampante.stampaTesto(testo, 1);
    }

}
