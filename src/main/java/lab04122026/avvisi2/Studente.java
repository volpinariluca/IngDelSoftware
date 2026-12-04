package lab04122026.avvisi2;

public abstract class Studente implements Observer {
    private final String nome;

    public Studente(String nome) {
        this.nome = nome;
    }

    public void aggiorna(String messaggio) {
        System.out.println(nome + " riceve: " + messaggio);
    }

}
