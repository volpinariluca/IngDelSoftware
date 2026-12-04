package lab04122026.stampante2;

public class VecchiaStampante {
    public void stampaTesto(String testo, int copie) {
        for (int i = 0; i < copie; i++) {
            System.out.println(testo);
        }
    }

}
