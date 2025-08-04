package Entities;

import exceptions.DadoDuplicadoException;
import exceptions.DadosInvalidosException;

import java.util.ArrayList;

public class Participante extends Pessoa{
    private String empresa;
    private ArrayList<Sessao> sessoesInscritas;

    public Participante(Long cpf, String email, String nome, String empresa)
            throws DadosInvalidosException, DadoDuplicadoException {
        super(cpf, email, nome);
        if(empresa.isBlank()){
            throw new DadosInvalidosException("A empresa inserida é invalida.");
        }
        else{
            this.empresa = empresa;
            sessoesInscritas = new ArrayList<>();
        }
    }
    public void addSessao(Sessao sessao){
        sessoesInscritas.add(sessao);
    }

    public void removeSessao(Sessao sessao){
        sessoesInscritas.remove(sessao);
    }

    @Override
    public void exibirDetalhes(){
        System.out.printf("\nNome: %s \nEmail:%s \nCPF:%d \nArea de atuação:%s \nSessões Administradas:%d ", getNome(),
                getEmail(), getCpf(), empresa, sessoesInscritas.size());
    }

    @Override
    public String toString() {
        return "Nome: " + getNome() + "Email: " + getEmail() + "Cpf: " + getCpf() +
                "areaDeAtuacao: '" + empresa + '\'' +
                ", sessoesMinistradas:" + sessoesInscritas.size();
    }
}
