public class EfeitoCorteProfundo extends StatusEffect {
    private int danoPorTurno;

    public EfeitoCorteProfundo(int duracao, int danoPorTurno) {
        super("Sangramento", duracao);
        this.danoPorTurno = danoPorTurno;
    }

    @Override
    public void aplicarEfeito(Personagem alvo) {
        this.alvo = alvo;
        System.out.println(alvo.getNome() + " está sangrando!");
    }

    @Override
    public void noInicioTurno() {
        if (alvo != null && !estaExpirado()) {
            alvo.receberDano(danoPorTurno);
            System.out.println(alvo.getNome() + " sofre " + danoPorTurno + " de dano por sangramento!");
        }
    }

    @Override
    public void noFimTurno() {
    }
}