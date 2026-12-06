package br.ufpb.dcx.maria.sistemadejogos;

public class JogoJaExisteException extends Exception{
    public JogoJaExisteException(String mensagem){
        super(mensagem);
    }

    public JogoJaExisteException(){
        super("ERRO: O jogo já existe no sistema!");
    }
}
