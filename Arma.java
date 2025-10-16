public interface Arma {
    ResultadoAtaque atacar(Personagem atacante, Personagem alvo);
    boolean podeEquipar(Personagem personagem);
    String getNome();
    int getCustoMana();
}