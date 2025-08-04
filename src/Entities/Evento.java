package Entities;

import exceptions.DadoDuplicadoException;
import exceptions.DadosInvalidosException;

import java.util.ArrayList;
import java.util.HashSet;

public class Evento {
    private String codigo;
    private String nome;
    private ArrayList<Sessao> sessoes;
    private ArrayList<Palestrante> palestrantes;
    private ArrayList<Participante> participantes;
    private static HashSet<String> listaCodigos = new HashSet<>();

    public Evento(String codigo, String nome) throws DadosInvalidosException, DadoDuplicadoException {
        if(listaCodigos.contains(codigo)){
            throw new DadoDuplicadoException("O codigo esta duplicado!");
        }
        if(codigo.isBlank() || nome.isBlank()){
            throw new DadosInvalidosException("Os dados inseridos foram invalidos.");
        }
        else{
            this.codigo = codigo;
            this.nome = nome;
            listaCodigos.add(codigo);
        }
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void addSessao(Sessao sessao){
        sessoes.add(sessao);
    }

    public void removeSessao(Sessao sessao){
        sessoes.remove(sessao);
    }

    public void addPalestrante(Palestrante palestrante){
        palestrantes.add(palestrante);
    }

    public void addParticipante(Participante participante){
        participantes.add(participante);
    }

    @Override
    public String toString() {
        return "Nome do evento: " + nome + "\nQuantidade de sessoes: " + sessoes.size() +
                "\niQuantidade de palestrantes: " + palestrantes.size() + "Número de participantesÇ "
                + participantes.size();
    }
}
