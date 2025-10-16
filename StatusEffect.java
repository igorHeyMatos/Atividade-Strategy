public abstract class StatusEffect {
    protected String nome;
    protected int duracao;
    protected Personagem alvo;
    
    public StatusEffect(String nome, int duracao) {
        this.nome = nome;
        this.duracao = duracao;
    }
    
    public abstract void aplicarEfeito(Personagem alvo);
    public abstract void noInicioTurno();
    public abstract void noFimTurno();
    
    public boolean estaExpirado() {
        return duracao <= 0;
    }
    
    public void diminuirDuracao() {
        duracao--;
    }
}