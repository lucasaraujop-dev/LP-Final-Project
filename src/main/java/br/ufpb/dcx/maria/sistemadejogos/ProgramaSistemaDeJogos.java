package br.ufpb.dcx.maria.sistemadejogos;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProgramaSistemaDeJogos {
    public static void main(String[] args) {
        GravadorDeJogos gravador = new GravadorDeJogos();
        List<Jogo> jogos = new ArrayList<>();
        try {
            jogos.addAll(gravador.recuperarJogos());
        } catch (IOException e) {
            System.out.println("Nenhum dado encontrado ainda. Inicializando lista vazia");
        }
        SistemaDeJogos sistema = new SistemaDeJogos(jogos);

        Scanner leitor = new Scanner(System.in);
        boolean continuar = true;
        while (continuar) {
            System.out.println("Digite uma opção:\n1.Cadastrar Jogo\n2.Pesquisar Jogo Por Categoria\n" +
                    "3.Pesquisar Jogo Por Nome\n4.Pesquisar Jogo Por Preço\n5.Pesquisar Se Jogo está Disponível\n" +
                    "6.Listar Jogos Cadastrados\n7.Sair");
            String opcao = leitor.nextLine();

            switch (opcao) {
                case "1":
                    System.out.println("Digite o código do jogo");
                    String codigoJogo = leitor.nextLine();
                    System.out.println("Digite o nome do jogo");
                    String nomeJogo = leitor.nextLine();
                    System.out.println("Digite o preço do jogo");
                    double precoJogo = Double.parseDouble(leitor.nextLine());
                    System.out.println("Digite a categoria do jogo");
                    String categoriaJogo = leitor.nextLine();
                    try {
                        sistema.cadastrarJogo(codigoJogo, nomeJogo, precoJogo, categoriaJogo, true);
                        gravador.gravarJogos(sistema.listarJogos());
                        System.out.println("Jogo Cadastrado Com Sucesso!");
                    } catch (JogoJaExisteException e) {
                        System.out.println(e.getMessage());
                    } catch (IOException e) {
                        System.out.println("Não foi possível cadastrar o jogo");
                    }
                    break;
                case "2":
                    System.out.println("Qual a categoria do jogo?");
                    String categoriaApesquisar = leitor.nextLine();
                    List<Jogo> jogosDaCategoria = sistema.pesquisarJogosPorCategoria(categoriaApesquisar);
                    if (jogosDaCategoria.isEmpty()) {
                        System.out.println("Categoria não encontrada!");
                    } else {
                        for (Jogo jogo : jogosDaCategoria) {
                            System.out.println(jogo);
                        }
                    }
                    break;
                case "3":
                    System.out.println("Qual o nome do jogo?");
                    String nomeApesquisar = leitor.nextLine();
                    List<Jogo> jogosComNome = sistema.pesquisarJogosPorNome(nomeApesquisar);
                    if (jogosComNome.isEmpty()) {
                        System.out.println("Nome de Jogo Não Encontrado!");
                    } else {
                        for (Jogo jogo : jogosComNome) {
                            System.out.println(jogo);
                        }
                    }
                    break;
                case "4":
                    System.out.println("Qual preço você deseja pesquisar?");
                    double precoApesquisar = Double.parseDouble(leitor.nextLine());
                    List<Jogo> jogosComPreco = sistema.pesquisarJogosPorPreco(precoApesquisar);
                    if (jogosComPreco.isEmpty()) {
                        System.out.println("Preço de Jogo Não Encontrado!");
                    } else {
                        for (Jogo jogo : jogosComPreco) {
                            System.out.println(jogo);
                        }
                    }
                    break;
                case "5":
                    System.out.println("Digite o nome do jogo:");
                    String nomeDoJogoApesquisar = leitor.nextLine();
                    try {
                        System.out.println(sistema.pesquisarSeJogoEstaDisponivel(nomeDoJogoApesquisar));
                    } catch (JogoNaoExisteException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "6":
                    List<Jogo> todosOsJogos = sistema.listarJogos();
                    if (todosOsJogos.isEmpty()) {
                        System.out.println("Nenhum jogo cadastrado.");
                    } else {
                        for (Jogo jogo : todosOsJogos) {
                            System.out.println(jogo);
                        }
                    }
                    break;
                case "7":
                    continuar = false;
                    System.out.println("Sistema finalizado. Volte Sempre!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }
}
