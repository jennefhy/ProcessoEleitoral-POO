package br.com.exemplo.eleicao;

import br.com.exemplo.eleicao.entidades.*;
import br.com.exemplo.eleicao.sistema.UrnaEletronica;

public class Main {
    public static void main(String[] args){
        // Criar a Urna
        UrnaEletronica urna = new UrnaEletronica();

        // Criar os Partidos
        Partido p1 = new Partido("Partido dos Trabaladores", "PT");
        Partido p2 = new Partido("Partido da Social Democracia", "PSDB");
        Partido p3 = new Partido("Movimento Democrático Brasileiro", "MDB");

        // Criar Candidatos
        Prefeito prefeito1 = new Prefeito("João Silva", p1, 13);
        Prefeito prefeito2 = new Prefeito("Raquel Souza", p2, 55);

        Vereador vereador1 = new Vereador("Nina Pereira", p1, 12123);
        Vereador vereador2 = new Vereador("Marcos Lima", p3, 14556);
        Vereador vereador3 = new Vereador("Beatriz Costa", p2, 45979);

        // Registrar os candidatos na urna
        urna.registrarCandidato(prefeito1);
        urna.registrarCandidato(prefeito2);
        urna.registrarCandidato(vereador1);
        urna.registrarCandidato(vereador2);
        urna.registrarCandidato(vereador3);

        // Criar Eleitores
        Eleitor eleitor1 = new Eleitor("Luiz Fernandes");
        Eleitor eleitor2 = new Eleitor("Luna Rocha");
        Eleitor eleitor3 = new Eleitor("Pedro Alves");
        Eleitor eleitor4 = new Eleitor("Ester Martins");
        Eleitor eleitor5 = new Eleitor("Enzo Gomes");
        Eleitor eleitor6 = new Eleitor("Carla Dias");

        // Simular a votação
        Voto voto1 = new Voto(eleitor1, 13);
        Voto voto2 = new Voto(eleitor2, 55);
        Voto voto3 = new Voto(eleitor3, 12123);
        Voto voto4 = new Voto(eleitor4, 14556);
        Voto voto5 = new Voto(eleitor5, 99999);
        Voto voto6 = new Voto(eleitor6, 55);

        // Apurar os votos e exibir resultados
        urna.receberVoto(voto1);   
        urna.receberVoto(voto2);   
        urna.receberVoto(voto3);   
        urna.receberVoto(voto4);   
        urna.receberVoto(voto5); 
        urna.receberVoto(voto6); 

        urna.exibirResultados();
    }
}