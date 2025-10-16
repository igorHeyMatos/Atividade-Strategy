public class EfeitoGolpeEsmagador extends StatusEffect {

    public EfeitoGolpeEsmagador(int duracao) {
        super("Atordoado", duracao);
    }

    @Override
    public void aplicarEfeito(Personagem alvo) {
        this.alvo = alvo;
        System.out.println(alvo.getNome() + " está atordoado!");
    }

    @Override
    public void noInicioTurno() {
        if (alvo != null && !estaExpirado()) {
            System.out.println(alvo.getNome() + " está atordoado e perdeu o turno!");
        }
    }

    @Override
    public void noFimTurno() {
    }
}