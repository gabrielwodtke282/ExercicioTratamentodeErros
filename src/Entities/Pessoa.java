package Entities;

import exceptions.DadoDuplicadoException;
import exceptions.DadosInvalidosException;

import java.util.HashSet;

public abstract class Pessoa {
    private Long cpf;
    private String nome;
    private String email;
    static HashSet<Long> listaCpfs = new HashSet<>();

    public Pessoa(Long cpf, String email, String nome) throws DadosInvalidosException, DadoDuplicadoException {
        if(nome.isBlank()){
            throw new DadosInvalidosException("O nome é invalido.");
        }
        else if(email.isBlank()){
            throw new DadosInvalidosException("Email invalido.");
        }
        else if(cpf == null){
            throw new DadosInvalidosException("cpf nulo.");
        }
        else if(listaCpfs.contains(cpf)){
            throw new DadoDuplicadoException("O cpf ja esta registrado");
        }
        this.cpf = cpf;
        this.email = email;
        this.nome = nome;
        listaCpfs.add(cpf);
    }

    public Long getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public abstract void exibirDetalhes();

}
