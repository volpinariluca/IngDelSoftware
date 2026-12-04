package lab04122026.report;

public abstract class ReportTestuale extends ReportInsegnamento{
    @Override
    protected void stampaIntestazione() {
        System.out.println("Studenti dell'insegnamento");
    }

    @Override
    protected void stampaChiusura() {
        System.out.println("Fine report");
    }

}
