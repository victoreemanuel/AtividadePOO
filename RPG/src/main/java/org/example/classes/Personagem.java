import java.util.Random;
import java.util.Scanner;

// Classe base
abstract class Personagem {
    protected String nome;
    protected int vida;
    protected int forca;
    protected boolean curouUltimoTurno = false;

    public Personagem(String nome, int vida, int forca) {
        this.nome = nome;
        this.vida = vida;
        this.forca = forca;
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public void atacar(Personagem outro) {
        Random rand = new Random();
        int dano = rand.nextInt(forca) + 1;
        outro.vida -= dano;
        System.out.println(nome + " atacou " + outro.nome + " e causou " + dano + " de dano!");
    }

    public void curar() {
        Random rand = new Random();
        int cura = rand.nextInt(20) + 10; // Cura entre 10 e 30
        vida += cura;
        System.out.println(nome + " se curou e recuperou " + cura + " de vida!");
    }

    public void mostrarStatus() {
        System.out.println(nome + " - Vida: " + vida);
    }

    public boolean isCurouUltimoTurno() {
        return curouUltimoTurno;
    }

    public void setCurouUltimoTurno(boolean curouUltimoTurno) {
        this.curouUltimoTurno = curouUltimoTurno;
    }
}

// Subclasse Jogador
class Jogador extends Personagem {
    public Jogador(String nome, int vida, int forca) {
        super(nome, vida, forca);
    }
}

// Subclasse Adversario
class Adversario extends Personagem {
    public Adversario(String nome, int vida, int forca) {
        super(nome, vida, forca);
    }
}

// Classes específicas de personagens
class Guerreiro extends Jogador {
    public Guerreiro() {
        super("Guerreiro", 120, 20);
    }
}

class Mago extends Jogador {
    public Mago() {
        super("Mago", 90, 30);
    }
}

class Arqueiro extends Jogador {
    public Arqueiro() {
        super("Arqueiro", 100, 25);
    }
}

// Classe principal
public class JogoRPG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("=== BATALHA RPG ===\n");
        System.out.println("Escolha seu personagem:");
        System.out.println("1 - Guerreiro (Vida: 120 | Força: 20)");
        System.out.println("2 - Mago (Vida: 90 | Força: 30)");
        System.out.println("3 - Arqueiro (Vida: 100 | Força: 25)");
        System.out.print("\nOpção: ");

        int escolha = sc.nextInt();
        Jogador jogador;

        switch (escolha) {
            case 1:
                jogador = new Guerreiro();
                break;
            case 2:
                jogador = new Mago();
                break;
            case 3:
                jogador = new Arqueiro();
                break;
            default:
                System.out.println("Opção inválida! Guerreiro selecionado por padrão.");
                jogador = new Guerreiro();
        }

        Adversario adversario = new Adversario("Goblin", 100, 20);

        System.out.println("\nVocê escolheu: " + jogador.nome);
        System.out.println("A batalha começou!\n");

        // Loop principal do jogo
        while (jogador.estaVivo() && adversario.estaVivo()) {
            System.out.println("\n===== Novo Turno =====");
            jogador.mostrarStatus();
            adversario.mostrarStatus();

            int acao;

            // Se o jogador se curou no último turno, só pode atacar
            if (jogador.isCurouUltimoTurno()) {
                System.out.println("\nVocê se curou no último turno, então agora só pode atacar!");
                System.out.println("1 - Atacar");
                System.out.print("Ação: ");
                acao = sc.nextInt();
                while (acao != 1) {
                    System.out.println("Opção inválida! Você deve atacar.");
                    System.out.print("Ação: ");
                    acao = sc.nextInt();
                }
            } else {
                System.out.println("\nEscolha sua ação:");
                System.out.println("1 - Atacar");
                System.out.println("2 - Curar-se");
                System.out.print("Ação: ");
                acao = sc.nextInt();
            }

            // Execução da ação
            if (acao == 1) {
                jogador.atacar(adversario);
                jogador.setCurouUltimoTurno(false);
            } else {
                jogador.curar();
                jogador.setCurouUltimoTurno(true);
            }

            // Verifica se o adversário ainda está vivo
            if (!adversario.estaVivo()) break;

            // Turno do adversário
            System.out.println("\nTurno do adversário...");
            int acaoAdv = rand.nextBoolean() ? 1 : 2;

            // Impede o adversário de curar dois turnos seguidos
            if (acaoAdv == 2 && adversario.isCurouUltimoTurno()) acaoAdv = 1;

            if (acaoAdv == 1) {
                adversario.atacar(jogador);
                adversario.setCurouUltimoTurno(false);
            } else {
                adversario.curar();
                adversario.setCurouUltimoTurno(true);
            }
        }

        // Resultado final
        System.out.println("\n===== FIM DE JOGO =====");
        if (jogador.estaVivo()) {
            System.out.println(jogador.nome + " venceu a batalha!");
        } else {
            System.out.println("O adversário venceu. Fim da jornada!");
        }

        sc.close();
    }
}
