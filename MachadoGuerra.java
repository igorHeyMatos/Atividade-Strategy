import java.util.Random;

public class MachadoGuerra implements Arma {
    private static int DANO_BASE = 18;
    private static int CUSTO_MANA = 5;
    private static double CHANCE_ATORDOAR = 0.25;
    private Random random = new Random();

    @Override
    public ResultadoAtaque atacar(Personagem atacante, Personagem alvo) {
        int dano = DANO_BASE;
        String mensagem = atacante.getNome() + " ataca com Machado de Guerra causando " + dano + " de dano!";
        StatusEffect efeito = null;

        if (random.nextDouble() < CHANCE_ATORDOAR) {
            efeito = new EfeitoGolpeEsmagador(1);
            mensagem += " Golpe Esmagador! Inimigo está atordoado!";
        }

        return new ResultadoAtaque(dano, mensagem, efeito);
    }

    @Override
    public boolean podeEquipar(Personagem personagem) {
        return personagem.getForca() >= 15;
    }

    @Override
    public String getNome() {
        return "Machado de Guerra";
    }

    @Override
    public int getCustoMana() {
        return CUSTO_MANA;
    }
}