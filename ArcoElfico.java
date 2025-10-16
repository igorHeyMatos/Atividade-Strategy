public class ArcoElfico implements Arma {
    private static int DANO_BASE = 12;
    private static int CUSTO_MANA = 15;

    @Override
    public ResultadoAtaque atacar(Personagem atacante, Personagem alvo) {
        int dano = DANO_BASE;
        String mensagem = atacante.getNome() + " dispara uma Chuva de Flechas causando " + dano + " de dano em área!";

        mensagem += " Ataque em área atinge todos os inimigos!";

        return new ResultadoAtaque(dano, mensagem);
    }

    @Override
    public boolean podeEquipar(Personagem personagem) {
        return personagem.getDestreza() >= 8;
    }

    @Override
    public String getNome() {
        return "Arco Élfico";
    }

    @Override
    public int getCustoMana() {
        return CUSTO_MANA;
    }
}