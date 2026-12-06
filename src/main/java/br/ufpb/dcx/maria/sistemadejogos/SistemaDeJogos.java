package br.ufpb.dcx.maria.sistemadejogos;

import java.util.ArrayList;
import java.util.List;

public class SistemaDeJogos implements SistemaControleDeJogos  {
    private List<Jogo> jogos;

    public SistemaDeJogos() {
        this.jogos = new ArrayList<>();
    }

    public SistemaDeJogos(List<Jogo> jogos) {
        this.jogos = new ArrayList<>(jogos);
    }

    public List<Jogo> listarJogos() {
        return new ArrayList<>(jogos);
    }

    @Override
    public void cadastrarJogo(String codigoJogo, String nomeJogo, double precoJogo, String categoriaJogo, boolean jogoDisponivel) throws JogoJaExisteException {
        for (Jogo j : jogos) {
            if (j.getCodigoJogo().equals(codigoJogo)) {
                throw new JogoJaExisteException("Jogo já existe no sistema!");
            }
        }
        jogos.add(new Jogo(codigoJogo, nomeJogo, precoJogo, categoriaJogo, jogoDisponivel));
    }

    @Override
    public List<Jogo> pesquisarJogosPorCategoria(String categoriaJogo) {
        List<Jogo> jogosPorCategoria = new ArrayList<>();
        for (Jogo j : this.jogos) {
            if (j.getCategoriaJogo().equalsIgnoreCase(categoriaJogo)) {
                jogosPorCategoria.add(j);
            }
        }
        return jogosPorCategoria;
    }

    @Override
    public List<Jogo> pesquisarJogosPorNome(String nomeJogo) {
        List<Jogo> jogosPorNome = new ArrayList<>();
        for (Jogo j : this.jogos) {
            if (j.getNomeJogo().equalsIgnoreCase(nomeJogo)) {
                jogosPorNome.add(j);
            }
        }
        return jogosPorNome;
    }

    @Override
    public List<Jogo> pesquisarJogosPorPreco(double precoJogo) {
        List<Jogo> jogosPorPreco = new ArrayList<>();
        for (Jogo j : this.jogos) {
            if (j.getPrecoJogo() == precoJogo) {
                jogosPorPreco.add(j);
            }
        }
        return jogosPorPreco;
    }

    @Override
    public String pesquisarSeJogoEstaDisponivel(String nomeJogo) throws JogoNaoExisteException {
        for (Jogo j : this.jogos) {
            if (j.getNomeJogo().equalsIgnoreCase(nomeJogo)) {
                if (j.getJogoDisponivel()) {
                    return "O jogo " + j.getNomeJogo() + " está disponível";
                } else {
                    return "O jogo " + j.getNomeJogo() + " não está disponível";
                }
            }
        }
        throw new JogoNaoExisteException("ERRO: O jogo não existe no sistema!");
    }
}
