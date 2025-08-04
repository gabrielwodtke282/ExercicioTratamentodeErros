package Entities;

import exceptions.DadoDuplicadoException;
import exceptions.DadosInvalidosException;
import exceptions.NaoEncontradoException;
import jdk.jfr.Event;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;

public class GerenciadorEventos {
    ArrayList<Evento> todosEventos;
    HashSet<String> listaCodigos;

    public GerenciadorEventos(){
        this.todosEventos = new ArrayList<>();
        this.listaCodigos = new HashSet<>();
    }

    public void cadastrarEvento(String codigo, String nome) throws DadoDuplicadoException, DadosInvalidosException {
        if(listaCodigos.contains(codigo)){throw new DadoDuplicadoException("Esse codigo ja é existente");}
        else{
            Evento evento = new Evento(codigo, nome);
            todosEventos.add(evento);
            listaCodigos.add(codigo);
            System.out.println("O evento foi adicionado! ");
        }
    }

    public void removerEvento(String codigo) throws NaoEncontradoException {
        for(Evento e : todosEventos){
            if(Objects.equals(e.getCodigo(), codigo)){
                todosEventos.remove(e);
                System.out.println("Objeto removido!");
                return;
            }
        }
        throw new NaoEncontradoException("O objeto não foi encontrado! ");
    }

    public Evento buscarEvento(String codigo) throws NaoEncontradoException {
        for(Evento e : todosEventos){
            if(Objects.equals(e.getCodigo(), codigo)){
                return e;
            }
        }
        throw new NaoEncontradoException("o evento não foi encontrada! ");
    }

    public void listarEventos(){
        for(Evento e : todosEventos){
            System.out.println(e);
        }
    }
}
