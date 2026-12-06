package br.ufpb.dcx.maria.sistemadejogos;

import java.util.List;

public interface SistemaControleDeJogos {
    public void cadastrarJogo(String codigoJogo, String nomeJogo, double precoJogo, String categoriaJogo, boolean jogoDisponivel)
            throws JogoJaExisteException;
    public List <Jogo> pesquisarJogosPorCategoria (String categoriaJogo);
    public List <Jogo> pesquisarJogosPorNome (String nomeJogo);
    public List <Jogo> pesquisarJogosPorPreco (double precoJogo);
    public String pesquisarSeJogoEstaDisponivel (String nomeJogo) throws JogoNaoExisteException;
}

