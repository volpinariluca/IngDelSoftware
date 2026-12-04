package lab04122026.report;

public class ReportHTML extends ReportInsegnamento{
    @Override
    protected void stampaIntestazione() {
        System.out.println("<html><body>");
    }

    @Override
    protected void stampaChiusura() {
        System.out.println("</body></html>");
    }

}
