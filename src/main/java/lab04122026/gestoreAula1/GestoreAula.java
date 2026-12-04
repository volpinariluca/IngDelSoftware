package lab04122026.gestoreAula1;

public class GestoreAula {
    ImpiantoAudio audio;
    Luci luci;
    Proiettore proj;

    public GestoreAula(ImpiantoAudio impiantoAudio, Luci luci, Proiettore proj){
        this.audio = impiantoAudio;
        this.luci = luci;
        this.proj = proj;
    }

    public void avviaLezione(){
        proj.accendi();
        luci.impostaIntensita(50);
        audio.accendi();
    }

    public void terminaLezione(){
        proj.spegni();
        luci.impostaIntensita(100);
        audio.spegni();
    }
}
