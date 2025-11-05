package org.example;

import org.example.classes.Arqueiro;
import org.example.classes.Guerreiro;
import org.example.classes.Mago;
import org.example.classes.Personagem;

import java.util.Random;
import java.util.Scanner;

public class JogoRPG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("=== JOGO RPG DE TURNOS ===");
        System.out.println("Escolha sua classe:");
        System.out.println("1 - Guerreiro");
        System.out.println("2 - Mago");
        System.out.println("3 - Arqueiro");
        System.out.print("Opção: ");
        int escolha = sc.nextInt();

        Personagem jogador;

        switch (escolha) {
            case 2 -> jogador = new Mago();
            case 3 -> jogador = new Arqueiro();
            default -> jogador = new Guerreiro();
        }

        Personagem[] classes = { new Guerreiro(), new Mago(), new Arqueiro() };
        Personagem adversario = classes[rand.nextInt(classes.length)];

        while (adversario.getNome().equals(jogador.getNome())) {
            adversario = classes[rand.nextInt(classes.length)];
        }

        System.out.println("\nVocê escolheu: " + jogador.getNome());
        System.out.println("Seu adversário é: " + adversario.getNome());

        while (jogador.estaVivo() && adversario.estaVivo()) {
            System.out.println("\n===== Novo Turno =====");
            jogador.mostrarStatus();
            adversario.mostrarStatus();

            System.out.println("\nEscolha sua ação:");
            System.out.println("1 - Atacar");
            System.out.println("2 - Curar-se");
            System.out.print("Ação: ");
            int acao = sc.nextInt();

            if (acao == 2 && jogador.isCurouUltimoTurno()) {
                System.out.println("Você não pode se curar duas vezes seguidas! Você atacará automaticamente.");
                acao = 1;
            }

            if (acao == 1) {
                jogador.atacar(adversario);
                jogador.setCurouUltimoTurno(false);
            } else {
                jogador.curar();
                jogador.setCurouUltimoTurno(true);
            }

            if (!adversario.estaVivo()) break;

            System.out.println("\nTurno do adversário...");
            int acaoAdv = rand.nextBoolean() ? 1 : 2;

            if (acaoAdv == 2 && adversario.isCurouUltimoTurno()) acaoAdv = 1;

            if (acaoAdv == 1) {
                adversario.atacar(jogador);
                adversario.setCurouUltimoTurno(false);
            } else {
                adversario.curar();
                adversario.setCurouUltimoTurno(true);
            }
        }

        System.out.println("\n===== FIM DE JOGO =====");

        if (jogador.estaVivo()) {
            System.out.println("🎉 Você venceu!");
        } else {
            System.out.println("💀 Você perdeu!");
        }

        sc.close();
    }
}
