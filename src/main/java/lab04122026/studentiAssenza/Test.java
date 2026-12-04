package lab04122026.studentiAssenza;

public class Test {
    public static void main(String[] args) {
        Docente docente = new Docente();
        Segreteria segreteria = new Segreteria();
        Tutor tutor = new Tutor();

        tutor.setSuccessivo(docente);
        docente.setSuccessivo(segreteria);

        /*
        tutor.gestisci(&quot;orario&quot;, &quot;Quando si tiene la lezione?&quot;);
        tutor.gestisci(&quot;didattica&quot;, &quot;Ho un dubbio sui design pattern.&quot;);
        tutor.gestisci(&quot;iscrizione&quot;, &quot;Come mi iscrivo all&#39;esame?&quot;);
        tutor.gestisci(&quot;altro&quot;, &quot;Ho perso una borraccia.&quot;);
        */
    }
}
