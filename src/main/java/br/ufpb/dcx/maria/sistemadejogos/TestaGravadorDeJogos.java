package br.ufpb.dcx.maria.sistemadejogos;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TestaGravadorDeJogos {
    public static void main(String [] args){

        GravadorDeJogos gravador = new GravadorDeJogos();

        List<Jogo> jogosList = new ArrayList<>();

        try {
            jogosList = gravador.recuperarJogos();
            System.out.println("Jogos recuperados com sucesso:"+ jogosList.size()+" novos jogos recuperados no sistema!");
        } catch(IOException e){
            System.out.println("Erro:Dados não recuperados");
            e.printStackTrace();
        }

        jogosList.add(new Jogo("J5557", "Resident Evil I", 90.00, "Terror", true));
        jogosList.add(new Jogo("J5558", "Resident Evil II", 200.00, "Terror", true));
        jogosList.add(new Jogo("J5559", "Resident Evil III", 300.00, "Terror", true));
        jogosList.add(new Jogo("J5560", "Stardew Valley", 30.00, "Indie", true));


        try {
            gravador.gravarJogos(jogosList);
            System.out.println("Dados salvos com sucesso!");
        } catch(IOException e){
            System.out.println("Dados não salvos");
            e.printStackTrace();
        }
    }
}