public class Guerreiro extends Personagem {
    private static double REDUCAO_DANO = 0.2;

    public Guerreiro(String nome) {
        super(nome, 15, 8, 5, 120, 50);
    }

    @Override
    public boolean podeUsarArma(Arma arma) {
        String nomeArma = arma.getNome();
        return nomeArma.contains("Espada") || nomeArma.contains("Machado");
    }

    @Override
    public void aplicarHabilidadePassiva() {
    }

    @Override
    public void receberDano(int dano) {
        int danoReduzido = (int) (dano * (1 - REDUCAO_DANO));
        super.receberDano(danoReduzido);
        System.out.println("Pele Dura reduz " + (dano - danoReduzido) + " de dano!");
    }
}