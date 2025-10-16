public class CajadoArcano implements Arma {
    private static int DANO_BASE = 8;
    private static int CUSTO_MANA = 25;

    @Override
    public ResultadoAtaque atacar(Personagem atacante, Personagem alvo) {
        int dano = DANO_BASE;
        String mensagem = atacante.getNome() + " lança Bola de Fogo com o Cajado Arcano causando " + dano + " de dano!";
        StatusEffect efeito = new EfeitoBolaFogo(2, 10);

        mensagem += " Inimigo está queimando!";

        return new ResultadoAtaque(dano, mensagem, efeito);
    }

    @Override
    public boolean podeEquipar(Personagem personagem) {
        return personagem.getInteligencia() >= 12;
    }

    @Override
    public String getNome() {
        return "Cajado Arcano";
    }

    @Override
    public int getCustoMana() {
        return CUSTO_MANA;
    }
}