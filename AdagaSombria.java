import java.util.Random;

public class AdagaSombria implements Arma {
    private static int DANO_BASE = 10;
    private static int CUSTO_MANA = 10;
    private static double CHANCE_SURPRESA = 0.4;
    private Random random = new Random();

    @Override
    public ResultadoAtaque atacar(Personagem atacante, Personagem alvo) {
        int dano = DANO_BASE;
        String mensagem = atacante.getNome() + " ataca com Adaga Sombria causando " + dano + " de dano!";

        if (random.nextDouble() < CHANCE_SURPRESA) {
            dano *= 3;
            mensagem = atacante.getNome() + " executa Ataque Furtivo com Adaga Sombria causando " + dano
                    + " de dano crítico!";
        }

        return new ResultadoAtaque(dano, mensagem);
    }

    @Override
    public boolean podeEquipar(Personagem personagem) {
        return personagem.getDestreza() >= 12;
    }

    @Override
    public String getNome() {
        return "Adaga Sombria";
    }

    @Override
    public int getCustoMana() {
        return CUSTO_MANA;
    }
}