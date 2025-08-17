public class Jogador {
    private String nome;
    private String time;
    private float caixa;

    public Jogador (String nome, String time, float caixa) {
        this.nome = nome;
        this.time = time;
        this.caixa = caixa;
    }

    @Override
    public String toString() {
        return ("\nNome: " + nome + "\nTime: " + time + "\nCaixa: R$" + caixa);
    }

    public String getNome() {
        return nome;
    }

    public float getCaixa() {
        return caixa;
    }

    public void setCaixa(float valor) {
        this.caixa = valor;
    }
}
