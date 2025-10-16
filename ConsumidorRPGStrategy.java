import java.util.Arrays;
import java.util.List;

public class ConsumidorRPGStrategy {
    public static void main(String[] args) {
        Guerreiro guerreiro = new Guerreiro("Guerreiro Espadachin");
        Arqueiro arqueiro = new Arqueiro("Arqueiro Elfo");
        Mago mago = new Mago("Mago das Montanhas");

        Arma espadaLonga = new EspadaLonga();
        Arma arcoElfico = new ArcoElfico();
        Arma cajadoArcano = new CajadoArcano();
        Arma machadoGuerra = new MachadoGuerra();
        Arma marretaZoio = new MarretaDoZoio();

        guerreiro.equiparArma(espadaLonga);
        arqueiro.equiparArma(arcoElfico);
        mago.equiparArma(cajadoArcano);

        Guerreiro inimigoGuerreiro = new Guerreiro("Guerreiro Inimigo Sombrio");
        Guerreiro inimigoGuerreiro2 = new Guerreiro("Guerreiro Inimigo Sombrio 2");

        inimigoGuerreiro.equiparArma(machadoGuerra);
        inimigoGuerreiro2.equiparArma(marretaZoio);

        List<Personagem> herois = Arrays.asList(guerreiro, arqueiro, mago);
        List<Personagem> inimigos = Arrays.asList(inimigoGuerreiro, inimigoGuerreiro2);

        SistemaBatalha sistemaBatalha = new SistemaBatalha(herois, inimigos);
        sistemaBatalha.iniciarBatalha();
    }
}