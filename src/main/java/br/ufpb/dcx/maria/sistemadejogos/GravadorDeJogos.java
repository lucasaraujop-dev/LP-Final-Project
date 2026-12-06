package br.ufpb.dcx.maria.sistemadejogos;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.io.FileReader;

public class GravadorDeJogos {
    public static final String NOME_ARQUIVO_JOGOS_DEFAULT = "jogos.txt";
    private String nomeArquivoDeJogos;

    public GravadorDeJogos(String nomeArquivo) {
        this.nomeArquivoDeJogos = nomeArquivo;
    }

    public GravadorDeJogos() {
        this(NOME_ARQUIVO_JOGOS_DEFAULT);
    }


    public List<Jogo> recuperarJogos() throws IOException {
        List<Jogo> jogos = new LinkedList<>();
        BufferedReader leitor = null;
        try {
            leitor = new BufferedReader(new FileReader(this.nomeArquivoDeJogos));
            boolean terminou = false;
            while (!terminou) {
                String linhaLida = leitor.readLine();
                if (linhaLida != null) {
                    String[] registros = linhaLida.split("(?<= - true)|(?<= - false)");
                    for (String registro : registros) {
                        if (registro.isBlank()) {
                            continue;
                        }
                        String[] dados = registro.trim().split(" - ");
                        String codigoJogo = dados[0];
                        String nomeJogo = dados[1];
                        double precoJogo = Double.parseDouble(dados[2]);
                        String categoriaJogo = dados[3];
                        boolean jogoDisponivel = Boolean.parseBoolean(dados[4]);
                        Jogo jogo = new Jogo(codigoJogo, nomeJogo, precoJogo, categoriaJogo, jogoDisponivel);
                        jogos.add(jogo);
                    }
                } else {
                    terminou = true;
                }
            }
            return jogos;
        } finally {
            if (leitor != null) {
                leitor.close();
            }
        }
    }

    public void gravarJogos(List<Jogo> jogos) throws IOException {
        BufferedWriter escritor = null;
        try {
            escritor = new BufferedWriter(new FileWriter(this.nomeArquivoDeJogos));
            for (Jogo j : jogos) {
                escritor.write(j.getCodigoJogo() + " - " + j.getNomeJogo() + " - " + j.getPrecoJogo() +
                        " - " + j.getCategoriaJogo() + " - " + j.getJogoDisponivel());
                escritor.newLine();
            }
        } finally {
            if (escritor != null) {
                escritor.close();
            }
        }
    }
}
