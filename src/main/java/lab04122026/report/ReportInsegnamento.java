package lab04122026.report;

public abstract class ReportInsegnamento {
    public final void generaReport() {
        stampaIntestazione();
        stampaStudenti();
        stampaChiusura();
    }

    protected void stampaStudenti() {
        System.out.println("Anna");
        System.out.println("Luca");
    }

    protected abstract void stampaIntestazione();
    protected abstract void stampaChiusura();

}
