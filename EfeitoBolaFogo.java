public class EfeitoBolaFogo extends StatusEffect {
    private int danoPorTurno;

    public EfeitoBolaFogo(int duracao, int danoPorTurno) {
        super("Queimadura", duracao);
        this.danoPorTurno = danoPorTurno;
    }

    @Override
    public void aplicarEfeito(Personagem alvo) {
        this.alvo = alvo;
        System.out.println(alvo.getNome() + " está queimando!");
    }

    @Override
    public void noInicioTurno() {
        if (alvo != null && !estaExpirado()) {
            alvo.receberDano(danoPorTurno);
            System.out.println(alvo.getNome() + " sofre " + danoPorTurno + " de dano por queimadura!");
        }
    }

    @Override
    public void noFimTurno() {
    }
}