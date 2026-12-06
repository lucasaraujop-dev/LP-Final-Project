package br.ufpb.dcx.maria.sistemadejogos;

import java.util.Objects;

public class Jogo {
    private String codigoJogo;
    private String nomeJogo;
    private double precoJogo;
    private String categoriaJogo;
    private boolean jogoDisponivel;

    public Jogo(String codigoJogo, String nomeJogo, double precoJogo, String categoriaJogo, boolean jogoDisponivel){
        this.codigoJogo = codigoJogo;
        this.nomeJogo = nomeJogo;
        this.precoJogo = precoJogo;
        this.categoriaJogo = categoriaJogo;
        this.jogoDisponivel = jogoDisponivel;
    }

    public String getCodigoJogo() {
        return codigoJogo;
    }

    public void setCodigoJogo(String codigoJogo) {
        this.codigoJogo = codigoJogo;
    }

    public String getNomeJogo() {
        return nomeJogo;
    }

    public void setNomeJogo(String nomeJogo) {
        this.nomeJogo = nomeJogo;
    }

    public double getPrecoJogo() {
        return precoJogo;
    }

    public void setPrecoJogo(double precoJogo) {
        this.precoJogo = precoJogo;
    }

    public String getCategoriaJogo() {
        return categoriaJogo;
    }

    public void setCategoriaJogo(String categoriaJogo) {
        this.categoriaJogo = categoriaJogo;
    }

    public boolean getJogoDisponivel() {
        return jogoDisponivel;
    }

    public void setJogoDisponivel(String nomeJogo, boolean jogoDisponivel) {
        this.nomeJogo = nomeJogo;
        this.jogoDisponivel = jogoDisponivel;
    }

    @Override
    public String toString() {
        return  " Código: " + codigoJogo + " Jogo: "+ nomeJogo +
                " Preço: R$ " + precoJogo +
                " Categoria: " + categoriaJogo ;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Jogo jogo = (Jogo) o;
        return Double.compare(precoJogo, jogo.precoJogo) == 0 && Objects.equals(codigoJogo, jogo.codigoJogo) && Objects.equals(nomeJogo, jogo.nomeJogo) && Objects.equals(categoriaJogo, jogo.categoriaJogo) && Objects.equals(jogoDisponivel, jogo.jogoDisponivel);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigoJogo, nomeJogo, precoJogo, categoriaJogo, jogoDisponivel);
    }
}
