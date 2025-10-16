import java.util.Random;

public class MarretaDoZoio implements Arma {
    private static int DANO_BASE = 16;
    private static int CUSTO_MANA = 20;
    private static double CHANCE_CURAR = 0.3;
    private Random random = new Random();

    @Override
    public ResultadoAtaque atacar(Personagem atacante, Personagem alvo) {
        int dano = DANO_BASE;
        String mensagem = atacante.getNome() + " ataca com Marreta do Zoio causando " + dano + " de dano!";

        if (random.nextDouble() < CHANCE_CURAR) {
            int quantidadeCura = 10;
            atacante.curar(quantidadeCura);
            mensagem += " Marreta Sagrada! " + atacante.getNome() + " cura " + quantidadeCura + " de vida!";
        }

        return new ResultadoAtaque(dano, mensagem);
    }

    @Override
    public boolean podeEquipar(Personagem personagem) {
        return personagem.getForca() >= 12 && personagem.getInteligencia() >= 8;
    }

    @Override
    public String getNome() {
        return "Marreta do Zoio";
    }

    @Override
    public int getCustoMana() {
        return CUSTO_MANA;
    }
}