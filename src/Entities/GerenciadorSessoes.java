package Entities;

import exceptions.*;

import java.util.ArrayList;
import java.util.HashSet;

public class GerenciadorSessoes {
    private ArrayList<Sessao> todasSessoes;
    private HashSet<String> listaCodigos;

    public GerenciadorSessoes() {
        this.todasSessoes = new ArrayList<>();
        this.listaCodigos = new HashSet<>();
    }

    public void CadastrarSessao(String codigo, String titulo, String data, String hora, Palestrante palestrante,
                                Local local) throws DadoDuplicadoException, VinculoInvalidoException, DadosInvalidosException {
        if (listaCodigos.contains(codigo)) {
            throw new DadoDuplicadoException("O codigo inserido ja esta cadastrado");
        } else {
            Sessao sessao = new Sessao(codigo, titulo, data, hora, palestrante, local);
            listaCodigos.add(codigo);
            todasSessoes.add(sessao);
            System.out.println("Sessao cadastrada com sucesso!");
        }
    }

    public Sessao buscarSessao(String codigo) throws NaoEncontradoException {
        for (Sessao s : todasSessoes) {
            if (s.getCodigo().equals(codigo)) {
                return s;
            }
        }
        throw new NaoEncontradoException("A sessão pesquisada não foi encontrada! ");
    }

    public void removerSessao(String codigo) throws NaoEncontradoException {
        for (Sessao s : todasSessoes) {
            if (s.getCodigo().equals(codigo)) {
                todasSessoes.remove(s);
                System.out.println("Sessao removida com sucesso!");
            }
        }
        throw new NaoEncontradoException("A sessão pesquisada não foi encontrada! ");
    }

    public void inscreverparticipante(Sessao sessao, Participante p)
            throws CapacidadeExcedidaException, DadosInvalidosException {
        sessao.inscreverParticipante(p);
    }

    public void desinscreverParticipante(Sessao sessao, Participante p){
        sessao.cancelarInscricaoParticipante(p);
    }

    public void listarSessao() {
        for (Sessao s : todasSessoes) {
            System.out.println(s);
        }

    }
}

