package Entities;

import exceptions.DadoDuplicadoException;
import exceptions.DadosInvalidosException;
import exceptions.NaoEncontradoException;

import java.util.ArrayList;
import java.util.HashSet;

public class GerenciadordePessoas {
    private ArrayList<Pessoa> todasPessoas;
    private HashSet<Long> todosCpfs;

    public GerenciadordePessoas(){
        this.todasPessoas = new ArrayList<>();
        this.todosCpfs = new HashSet<>();
    }

    public void cadastrarPalestrante(Long cpf, String email, String nome, String areaDeAtuacao)
            throws DadoDuplicadoException, DadosInvalidosException {
        if(todosCpfs.contains(cpf)){
            throw new DadoDuplicadoException("O cpf inserido ja esta cadastrado no sistema!");
        }
        else{
            Palestrante palestrante = new Palestrante(cpf, email, nome, areaDeAtuacao);
            todosCpfs.add(cpf);
            todasPessoas.add(palestrante);
            System.out.println("o palestrante foi cadastrado!");
            
        }

    }

    public void cadastrarParticipante(Long cpf, String email, String nome, String empresa)
            throws DadoDuplicadoException, DadosInvalidosException {
        if(todosCpfs.contains(cpf)){
            throw new DadoDuplicadoException("O cpf inserido ja esta cadastrado! ");
        }
        else{
            Participante participante = new Participante(cpf, email, nome, empresa);
            todosCpfs.add(cpf);
            todasPessoas.add(participante);
            System.out.println("o participante foi cadastrado!");

        }
    }
    public Pessoa buscarPessoa(long cpf) throws NaoEncontradoException {
        for(Pessoa p : todasPessoas){
            if(p.getCpf() == cpf){
                return p;
            }
        }
        throw new NaoEncontradoException("A pessoa não foi encontrada! ");
    }

    public void removerPessoa(long cpf){
        for(Pessoa p : todasPessoas){
            if(p.getCpf() == cpf){
                todasPessoas.remove(p);
            }
        }
    }

    public void listarPessoas(){
        for(Pessoa p : todasPessoas){
            p.exibirDetalhes();
        }
    }




}
