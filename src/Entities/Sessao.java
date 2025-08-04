package Entities;

import exceptions.CapacidadeExcedidaException;
import exceptions.DadoDuplicadoException;
import exceptions.DadosInvalidosException;
import exceptions.VinculoInvalidoException;

import java.util.ArrayList;
import java.util.HashSet;

public class Sessao {
    private String codigo;
    private String titulo;
    private String data;
    private String hora;
    private Palestrante palestrante;
    private Local local;
    private ArrayList<Participante> participantesInscritos = new ArrayList<>();
    private static HashSet<String> listaCodigos = new HashSet<>();

    public Sessao(String codigo, String titulo, String data, String hora, Palestrante palestrante, Local local)
            throws VinculoInvalidoException, DadosInvalidosException, DadoDuplicadoException {
        if(listaCodigos.contains(codigo)){
            throw new DadoDuplicadoException("O codigo esta duplicado!");
        }
        if (validador(codigo) && validador(titulo) && validador(data) && validador(hora)) {
            if (palestrante != null && local != null) {
                this.codigo = codigo;
                this.titulo = titulo;
                this.data = data;
                this.hora = hora;
                this.palestrante = palestrante;
                this.local = local;
                listaCodigos.add(codigo);
            } else {
                throw new VinculoInvalidoException("O palestrante ou o local são invalidos");
            }
        } else {
            throw new DadosInvalidosException("Os dados inseridos são invalidos!");
        }

    }

    public boolean validador(String str){
        if(str.isBlank() || str == null){
            return false;
        }
        else{
            return true;
        }
    }

    public void inscreverParticipante(Participante participante) throws DadosInvalidosException, CapacidadeExcedidaException {
        if (participantesInscritos.contains(participante) || participante == null) {
            throw new DadosInvalidosException("O participante é inválido pra inscrição.");
        } else if (participantesInscritos.size() >= local.getCapacidadeMaxima()) {
            throw new CapacidadeExcedidaException("A capacida maxima foi atingida e o participante não poderá ser " +
                    "inscrito");

        }
        else{
            participantesInscritos.add(participante);
            participante.addSessao(this);
        }
    }

    public void cancelarInscricaoParticipante(Participante participante){
        participantesInscritos.remove(participante);
        participante.removeSessao(this);
    }

    @Override
    public String toString() {
        return
                "codigo: " + codigo + '\'' +
                "titulo: " + titulo + '\'' +
                "data: " + data + '\'' +
                "hora:"  + hora + '\'' +
                "palestrante: " + palestrante +
                "local: " + local +
                "participantesInscritos: " + participantesInscritos;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Palestrante getPalestrante() {
        return palestrante;
    }

    public void setPalestrante(Palestrante palestrante) {
        this.palestrante = palestrante;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public Local getLocal() {
        return local;
    }

    public void setLocal(Local local) {
        this.local = local;
    }

    public ArrayList<Participante> getParticipantesInscritos() {
        return participantesInscritos;
    }

    public void setParticipantesInscritos(ArrayList<Participante> participantesInscritos) {
        this.participantesInscritos = participantesInscritos;
    }
}
