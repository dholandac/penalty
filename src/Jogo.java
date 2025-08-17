import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

public class Jogo {
    private ArrayList<Jogador> jogadores = new ArrayList<>();
    private ArrayList<Partida> partidas = new ArrayList<>();
    private int id = 0;
    Scanner sc = new Scanner(System.in);

    public void menu() {
        Scanner sc = new Scanner(System.in);
        String opcao;

        System.out.println("\n-- Penalty --\nSelecione uma opção:\n1) Registrar jogador\n2) Listar jogadores\n3) Listar partidas\n4) Iniciar partida");
        opcao = sc.nextLine();

        switch (opcao) {
            case "1":
                registrarJogador();
                break;
            case "2":
                listarJogador();
                break;
            case "3":
                listarPartida();
                break;
            case "4":
                iniciarPartida();
                break;
            default:
                System.out.println("\nOpção inválida!");
                sc.close();
                break;
        }
    }

    public void registrarJogador() {
        String nome = "";
        String time = "";
        boolean nomeRep = false;
        float caixa = 0;

        System.out.println("\n-- Registrar jogador --");

        while (true) {
            nomeRep = false;

            System.out.println("Insira o nome do jogador: ");
            nome = sc.nextLine();

            if (!jogadores.isEmpty()) {
                for (Jogador j : jogadores) {
                    if (Objects.equals(j.getNome(), nome)) {
                        System.out.println("\nO nome inserido já foi registrado anteriormente!\n");
                        nomeRep = true;
                    }
                }
            }
            else {
                nomeRep = false;
            }

            if (!nomeRep) {
                break;
            }
        }

        System.out.println("Insira o nome do time: ");
        time = sc.nextLine();

        while (true) {
            System.out.println("Insira o caixa do jogador: ");
            caixa = Float.parseFloat(sc.nextLine());

            if (caixa<0) {
                System.out.println("\nO valor de caixa não pode ser negativo!\n");
            }
            else {
                break;
            }
        }

        jogadores.add(new Jogador (nome,time,caixa));
        System.out.println("\nJogador registrado!\nNome: " + nome + "\nTime: " + time + "\nCaixa: R$" + caixa);

        menu();
    }

    public void listarJogador() {
        System.out.println("\n-- Informações --");
        for (Jogador j : jogadores) {
            System.out.println(j);
        }

        menu();
    }

    public void listarPartida() {
        System.out.println("\n-- Informações --");
        for (Partida p : partidas) {
            System.out.println(p);
        }

        menu();
    }

    public void iniciarPartida() {
        String jogUm = "";
        String jogDois = "";
        String jogVen = "";
        String jogLista = "\n-- Jogadores disponíveis --\n";
        boolean jogEncontrado = false;
        int ponUm = 0;
        int ponDois = 0;
        float aposta = 0;
        id = id + 1;

        if (jogadores.size() < 2) {
            System.out.println("\nNão é possível criar uma partida sem no mínimo dois jogadores!");
            menu();
        }

        for (Jogador j : jogadores) {
            if (j != jogadores.getLast()) {
                jogLista += j.getNome() + ", ";
            }
            else {
                jogLista += j.getNome();
            }
        }
        System.out.println(jogLista);

        while (true) {
            System.out.println("\n-- Iniciar partida --\nInsira o nome do primeiro jogador: ");
            jogUm = sc.nextLine();

            for (Jogador j : jogadores) {
                if (Objects.equals(j.getNome(), jogUm)) {
                    System.out.println("Primeiro jogador selecionado: " + jogUm);
                    jogEncontrado = true;
                    break;
                }
            }

            if (jogEncontrado) {
                break;
            }
            else {
                System.out.println("\nO nome inserido não corresponde a um jogador registrado!");
            }
        }

        jogEncontrado = false;
        while (true) {
            System.out.println("\nInsira o nome do segundo jogador: ");
            jogDois = sc.nextLine();

            for (Jogador j : jogadores) {
                if (Objects.equals(j.getNome(), jogDois)) {
                    if (!Objects.equals(jogDois, jogUm)) {
                        System.out.println("Segundo jogador selecionado: " + jogDois);
                        jogEncontrado = true;
                        break;
                    }
                    else {
                        break;
                    }
                }
            }

            if (!Objects.equals(jogDois, jogUm)) {
                if (jogEncontrado) {
                    break;
                }
                else {
                    System.out.println("\nO nome inserido não corresponde a um jogador registrado!");
                }
            }
            else {
                System.out.println("\nO segundo jogador selecionado não pode ser igual ao primeiro!");
            }
        }

        while (true) {
            System.out.println("\nInsira o valor da aposta: ");
            aposta = Float.parseFloat(sc.nextLine());

            if (exibirCaixa(jogUm) >= aposta/2 && exibirCaixa(jogDois) >= aposta/2) {
                System.out.println("Aposta definida para R$" + aposta + "!\nCada jogador paga R$" + aposta/2 + "!");
                retirarDinheiro(jogUm,aposta/2);
                retirarDinheiro(jogDois,aposta/2);
                break;
            }
            else {
                System.out.println("\nNem todos os jogadores possuem o valor de R$" + aposta/2 + " em caixa!");
            }
        }

        System.out.println("\n-- Turno do jogador: " + jogUm + " --");
        for (int i = 1; i<6; i++) {
            System.out.println("Tentativa " + i);
            if (rolarDado() > 3) {
                System.out.println("Gol do " + jogUm + "!");
                ponUm++;
            }
            else {
                System.out.println("Defesa do " + jogDois + "!");
            }
        }

        System.out.println("\n-- Turno do jogador: " + jogDois + " --");
        for (int i = 1; i<6; i++) {
            System.out.println("Tentativa " + i);
            if (rolarDado() > 3) {
                System.out.println("Gol do " + jogDois + "!");
                ponDois++;
            }
            else {
                System.out.println("Defesa do " + jogUm + "!");
            }
        }

        if (ponUm>ponDois) {
            jogVen = jogUm;
        }
        else if (ponDois>ponUm) {
            jogVen = jogDois;
        }
        else {
            jogVen = "Empate";
        }

        if (Objects.equals(jogVen, "Empate")) {
            System.out.println("\nO resultado final foi empate!\nCada jogador recebe o valor de R$" + aposta/2 + " de volta para o caixa!");
        }
        else {
            depositarDinheiro(jogVen, aposta);

            System.out.println("\nO resultado final foi vitória para o jogador " + jogVen + "!");
            System.out.println("O valor de R$" + aposta + " foi depositado em sua conta!");
        }

        partidas.add(new Partida(jogUm,jogDois,jogVen,ponUm,ponDois,aposta,id));

        menu();
    }

    public float exibirCaixa(String nome) {
        for (Jogador j : jogadores) {
            if (Objects.equals(j.getNome(), nome)) {
                return j.getCaixa();
            }
        }

        return 0;
    }

    public void depositarDinheiro(String nome, float aposta) {
        for (Jogador j : jogadores) {
            if (Objects.equals(j.getNome(), nome)) {
                j.setCaixa(j.getCaixa() + aposta);
            }
        }
    }

    public void retirarDinheiro(String nome, float valor) {
        for (Jogador j : jogadores) {
            if (Objects.equals(j.getNome(), nome)) {
                j.setCaixa(j.getCaixa() - valor);
            }
        }
    }

    public int rolarDado() {
        return (int) ((Math.random() * (6 - 1)) + 1);
    }
}
