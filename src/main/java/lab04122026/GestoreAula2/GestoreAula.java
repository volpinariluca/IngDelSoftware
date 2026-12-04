package lab04122026.GestoreAula2;

public class GestoreAula {
    ImpiantoAudio audio;
    Luci luci;
    Proiettore proj;
    private StrategiaLuci strategia;

    public GestoreAula(ImpiantoAudio impiantoAudio, Luci luci, Proiettore proj, StrategiaLuci strategia){
        this.audio = impiantoAudio;
        this.luci = luci;
        this.proj = proj;
        this.strategia = strategia;
    }

    public void setStrategia(StrategiaLuci strategia){
        this.strategia = strategia;
    }

    public void avviaLezione(){
        proj.accendi();
        strategia.regola(luci);
        audio.accendi();
    }

    public void terminaLezione(){
        proj.spegni();
        strategia.regola(luci);
        audio.spegni();
    }
}
