public class Mago extends Personagem {
    private static int REGENERACAO_MANA = 10;

    public Mago(String nome) {
        super(nome, 5, 7, 18, 70, 150);
    }

    @Override
    public boolean podeUsarArma(Arma arma) {
        String nomeArma = arma.getNome();
        return nomeArma.contains("Cajado") || nomeArma.contains("Adaga");
    }

    @Override
    public void aplicarHabilidadePassiva() {
    }

    public void regenerarMana() {
        mana += REGENERACAO_MANA;
        if (mana > manaMaxima)
            mana = manaMaxima;
        System.out.println(getNome() + " regenerou " + REGENERACAO_MANA + " de mana!");
    }
}