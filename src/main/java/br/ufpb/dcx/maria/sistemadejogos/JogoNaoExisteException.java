package br.ufpb.dcx.maria.sistemadejogos;

public class JogoNaoExisteException extends Exception{
    public JogoNaoExisteException(String mensagem){
        super(mensagem);
    }

    public JogoNaoExisteException(){
        super("ERRO: Jogo não está disponível no sistema!");
    }
}