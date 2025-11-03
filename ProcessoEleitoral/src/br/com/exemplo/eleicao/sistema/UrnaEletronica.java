package br.com.exemplo.eleicao.sistema;

import br.com.exemplo.eleicao.entidades.Voto;
import br.com.exemplo.eleicao.interfaces.Candidato;
import java.util.ArrayList;
import java.util.List;

public class UrnaEletronica {
    private List<Candidato> candidatosRegistrados;
    private List<Voto> votosComputados;

    public UrnaEletronica() {
        this.candidatosRegistrados = new ArrayList<>();
        this.votosComputados = new ArrayList<>();
    }

    public void registrarCandidato(Candidato novoCandidato) {
        for (Candidato candidato : candidatosRegistrados) {
            if (candidato.getNumeroCandidato() == novoCandidato.getNumeroCandidato()) {
                System.out.println("Erro: Já existe um candidato registrado com o número " + candidato.getNumeroCandidato() + ".");
                return;
            }
        }
        candidatosRegistrados.add(novoCandidato);
        System.out.println("Candidato registrado com sucesso.");
    }

    public void receberVoto(Voto voto) {
        int numeroVotado = voto.getnumeroCandidatoVotado();
        Candidato candidatoEncontrado = null;
        
        for (Candidato candidato : candidatosRegistrados) {
            if (candidato.getNumeroCandidato() == numeroVotado) {
                candidatoEncontrado = candidato;
                break;
            }
        }
        if (candidatoEncontrado != null) {
            candidatoEncontrado.receberVoto();
            votosComputados.add(voto);
            System.out.println("Voto para o número " + numeroVotado + " confirmado!");
        } else {
            System.out.println("Voto nulo (cadidato " + numeroVotado + " não encontrado).");
        }
    }

    public void exibirResultados() {
        System.out.println("\n========= Resultados da Eleição =========");
        if (candidatosRegistrados.isEmpty()) {
            System.out.println("Nenhum candidato registrado.");
            return;
        }
        
        for (Candidato candidato : candidatosRegistrados) {
            candidato.exibirDados();
            System.out.println("Total de Votos: " + candidato.getTotalVotos());
            System.out.println("-----------------------------------");
        }
    }

    public List<Candidato> getCandidatosRegistrados() {
        return candidatosRegistrados;
    }
}