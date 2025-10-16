public class Paladino extends Personagem {
    private static double REDUCAO_DANO = 0.15;
    private static int QUANTIDADE_CURA = 5;

    public Paladino(String nome) {
        super(nome, 12, 9, 10, 100, 80);
    }

    @Override
    public boolean podeUsarArma(Arma arma) {
        String nomeArma = arma.getNome();
        return nomeArma.contains("Espada") || nomeArma.contains("Martelo") ||
                nomeArma.contains("Machado");
    }

    @Override
    public void aplicarHabilidadePassiva() {
    }

    @Override
    public void efeitosFimTurno() {
        super.efeitosFimTurno();
        if (estaVivo() && vida < vidaMaxima) {
            curar(QUANTIDADE_CURA);
            System.out.println(getNome() + " é abençoado e cura " + QUANTIDADE_CURA + " de vida!");
        }
    }

    @Override
    public void receberDano(int dano) {
        int danoReduzido = (int) (dano * (1 - REDUCAO_DANO));
        super.receberDano(danoReduzido);
        System.out.println("Armadura Abençoada reduz " + (dano - danoReduzido) + " de dano!");
    }
}