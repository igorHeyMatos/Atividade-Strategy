import java.util.ArrayList;
import java.util.List;

public class SistemaBatalha {
    private List<Personagem> herois;
    private List<Personagem> inimigos;
    private int turnoAtual;
    private boolean batalhaTerminada;

    public SistemaBatalha(List<Personagem> herois, List<Personagem> inimigos) {
        this.herois = new ArrayList<>(herois);
        this.inimigos = new ArrayList<>(inimigos);
        this.turnoAtual = 0;
        this.batalhaTerminada = false;
    }

    public void iniciarBatalha() {
        System.out.println("=== BATALHA INICIADA!!! ===");

        List<Personagem> todosCombatentes = new ArrayList<>();
        todosCombatentes.addAll(herois);
        todosCombatentes.addAll(inimigos);

        while (!batalhaTerminada) {
            turnoAtual++;
            System.out.println("\n<--- Turno ( " + turnoAtual + " ) --->");

            for (Personagem combatente : todosCombatentes) {
                if (!combatente.estaVivo())
                    continue;

                combatente.processarEfeitosStatus();

                if (combatente.estaVivo()) {
                    executarTurno(combatente);
                    combatente.efeitosFimTurno();
                }

                verificarFimBatalha();
                if (batalhaTerminada)
                    break;
            }

            todosCombatentes.stream()
                    .filter(c -> c instanceof Mago && c.estaVivo())
                    .forEach(c -> ((Mago) c).regenerarMana());

            if (turnoAtual > 50) {
                System.out.println("Batalha muito longa! Deu empate!!!");
                batalhaTerminada = true;
            }
        }

        terminarBatalha();
    }

    private void executarTurno(Personagem atacante) {
        System.out.println("\n<------- Turno de ( " + atacante.getNome() + " ) ------->");

        Personagem alvo = encontrarAlvo(atacante);
        if (alvo == null)
            return;

        ResultadoAtaque resultado = atacante.atacar(alvo);
        if (resultado != null) {
            System.out.println(resultado.getMensagem());
            alvo.receberDano(resultado.getDano());

            if (resultado.getEfeitoAplicado() != null) {
                alvo.adicionarEfeitoStatus(resultado.getEfeitoAplicado());
            }

            System.out.println(alvo.getNome() + " tem " + alvo.getVida() + " de vida restante...");
        }

        if (Math.random() < 0.1 && atacante.getArmaAtual() != null) {
            System.out.println(atacante.getNome() + " está considerando trocar de arma...");
        }
    }

    private Personagem encontrarAlvo(Personagem atacante) {
        List<Personagem> alvosPossiveis = herois.contains(atacante) ? inimigos : herois;
        return alvosPossiveis.stream()
                .filter(Personagem::estaVivo)
                .findFirst()
                .orElse(null);
    }

    private void verificarFimBatalha() {
        boolean todosHeroisMortos = herois.stream().noneMatch(Personagem::estaVivo);
        boolean todosInimigosMortos = inimigos.stream().noneMatch(Personagem::estaVivo);

        if (todosHeroisMortos || todosInimigosMortos) {
            batalhaTerminada = true;
        }
    }

    private void terminarBatalha() {
        System.out.println("\n=== BATALHA FINALIZADA!!! ===");

        boolean heroisVenceram = inimigos.stream().noneMatch(Personagem::estaVivo);
        boolean inimigosVenceram = herois.stream().noneMatch(Personagem::estaVivo);

        if (heroisVenceram) {
            System.out.println("Os HERÓIS venceram a batalha!!!");
        } else if (inimigosVenceram) {
            System.out.println("Os INIMIGOS venceram a batalha!!!");
        } else {
            System.out.println("A batalha terminou em empate!!!");
        }

        System.out.println("\n* Status Final: *");
        System.out.println("Heróis:");
        herois.forEach(h -> System.out.println("  " + h.getNome() + ": " +
                (h.estaVivo() ? h.getVida() + " HP" : "MORTO")));
        System.out.println("Inimigos:");
        inimigos.forEach(i -> System.out.println("  " + i.getNome() + ": " +
                (i.estaVivo() ? i.getVida() + " HP" : "MORTO")));
    }
}