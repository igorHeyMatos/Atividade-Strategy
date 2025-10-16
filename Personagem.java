import java.util.ArrayList;
import java.util.List;

public abstract class Personagem {
    protected String nome;
    protected int forca;
    protected int destreza;
    protected int inteligencia;
    protected int vida;
    protected int vidaMaxima;
    protected int mana;
    protected int manaMaxima;
    protected Arma armaAtual;
    protected List<StatusEffect> efeitosStatus;

    public Personagem(String nome, int forca, int destreza, int inteligencia,
            int vida, int mana) {
        this.nome = nome;
        this.forca = forca;
        this.destreza = destreza;
        this.inteligencia = inteligencia;
        this.vidaMaxima = vida;
        this.vida = vida;
        this.manaMaxima = mana;
        this.mana = mana;
        this.efeitosStatus = new ArrayList<>();
    }

    public abstract boolean podeUsarArma(Arma arma);

    public abstract void aplicarHabilidadePassiva();

    public ResultadoAtaque atacar(Personagem alvo) {
        if (armaAtual == null) {
            System.out.println(nome + " não tem arma equipada!");
            return null;
        }

        if (!podeUsarArma(armaAtual)) {
            System.out.println(nome + " não pode usar esta arma!");
            return null;
        }

        if (mana < armaAtual.getCustoMana()) {
            System.out.println(nome + " não tem mana suficiente!");
            return null;
        }

        mana -= armaAtual.getCustoMana();
        return armaAtual.atacar(this, alvo);
    }

    public void equiparArma(Arma arma) {
        if (podeUsarArma(arma) && arma.podeEquipar(this)) {
            this.armaAtual = arma;
            System.out.println(nome + " equipou " + arma.getNome());
        } else {
            System.out.println(nome + " não pode equipar " + arma.getNome());
        }
    }

    public void receberDano(int dano) {
        vida -= dano;
        if (vida < 0)
            vida = 0;
    }

    public void curar(int quantidade) {
        vida += quantidade;
        if (vida > vidaMaxima)
            vida = vidaMaxima;
    }

    public void adicionarEfeitoStatus(StatusEffect efeito) {
        efeitosStatus.add(efeito);
        efeito.aplicarEfeito(this);
    }

    public void processarEfeitosStatus() {
        efeitosStatus.removeIf(StatusEffect::estaExpirado);
        efeitosStatus.forEach(StatusEffect::noInicioTurno);
    }

    public void efeitosFimTurno() {
        efeitosStatus.forEach(StatusEffect::noFimTurno);
        efeitosStatus.forEach(StatusEffect::diminuirDuracao);
        efeitosStatus.removeIf(StatusEffect::estaExpirado);
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public String getNome() {
        return nome;
    }

    public int getForca() {
        return forca;
    }

    public int getDestreza() {
        return destreza;
    }

    public int getInteligencia() {
        return inteligencia;
    }

    public int getVida() {
        return vida;
    }

    public int getMana() {
        return mana;
    }

    public Arma getArmaAtual() {
        return armaAtual;
    }
}