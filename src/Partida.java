public class Partida {
    private String jogUm;
    private String jogDois;
    private String jogVen;
    private int ponUm;
    private int ponDois;
    private float aposta;
    private int id;

    public Partida (String jogUm, String jogDois, String jogVen, int ponUm, int ponDois, float aposta, int id) {
        this.jogUm = jogUm;
        this.jogDois = jogDois;
        this.jogVen = jogVen;
        this.ponUm = ponUm;
        this.ponDois = ponDois;
        this.aposta = aposta;
        this.id = id;
    }

    @Override
    public String toString() {
        return ("\n-- Partida: "+ id + " --\n" + jogUm + " vs. " + jogDois + "\nAposta: " + aposta + "\nPontuação: " + ponUm + "x" + ponDois + "\nVencedor: " + jogVen);
    }
}