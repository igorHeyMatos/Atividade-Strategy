import java.util.Random;

public class Arqueiro extends Personagem {
    private static double CHANCE_ESQUIVA = 0.25;
    private Random random = new Random();

    public Arqueiro(String nome) {
        super(nome, 8, 15, 7, 90, 80);
    }

    @Override
    public boolean podeUsarArma(Arma arma) {
        String nomeArma = arma.getNome();
        return nomeArma.contains("Arco") || nomeArma.contains("Adaga");
    }

    @Override
    public void aplicarHabilidadePassiva() {
    }

    @Override
    public void receberDano(int dano) {
        if (random.nextDouble() < CHANCE_ESQUIVA) {
            System.out.println(getNome() + " esquivou do ataque!");
            return;
        }
        super.receberDano(dano);
    }
}