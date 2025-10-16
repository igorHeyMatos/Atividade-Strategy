public class ResultadoAtaque {
    private int dano;
    private String mensagem;
    private StatusEffect efeitoAplicado;

    public ResultadoAtaque(int dano, String mensagem) {
        this.dano = dano;
        this.mensagem = mensagem;
    }

    public ResultadoAtaque(int dano, String mensagem, StatusEffect efeitoAplicado) {
        this.dano = dano;
        this.mensagem = mensagem;
        this.efeitoAplicado = efeitoAplicado;
    }

    public int getDano() {
        return dano;
    }

    public String getMensagem() {
        return mensagem;
    }

    public StatusEffect getEfeitoAplicado() {
        return efeitoAplicado;
    }
}