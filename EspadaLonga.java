import java.util.Random;

public class EspadaLonga implements Arma {
    private static int DANO_BASE = 15;
    private static int CUSTO_MANA = 0;
    private static double CHANCE_SANGRAMENTO = 0.3;
    private Random random = new Random();

    @Override
    public ResultadoAtaque atacar(Personagem atacante, Personagem alvo) {
        int dano = DANO_BASE;
        String mensagem = atacante.getNome() + " ataca com Espada Longa causando " + dano + " de dano!";
        StatusEffect efeito = null;

        if (random.nextDouble() < CHANCE_SANGRAMENTO) {
            efeito = new EfeitoCorteProfundo(3, 5);
            mensagem += " Corte Profundo! Inimigo está sangrando!";
        }

        return new ResultadoAtaque(dano, mensagem, efeito);
    }

    @Override
    public boolean podeEquipar(Personagem personagem) {
        return personagem.getForca() >= 10;
    }

    @Override
    public String getNome() {
        return "Espada Longa";
    }

    @Override
    public int getCustoMana() {
        return CUSTO_MANA;
    }
}