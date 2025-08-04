package Entities;

import exceptions.DadoDuplicadoException;
import exceptions.DadosInvalidosException;

import java.util.ArrayList;

public class Palestrante extends Pessoa{
    private String areaDeAtuacao;
    private ArrayList<Sessao> sessoesMinistradas;

    public Palestrante(Long cpf, String email, String nome, String areaDeAtuacao) throws DadosInvalidosException, DadoDuplicadoException {
        super(cpf, email, nome);
        if(areaDeAtuacao.isBlank() || areaDeAtuacao == null){
            throw new DadosInvalidosException("A area de atuação inserida é invalida.");
        }
        else{
            this.areaDeAtuacao = areaDeAtuacao;
            sessoesMinistradas = new ArrayList<>();
        }
   }

   public void addSessao(Sessao sessao){
        sessoesMinistradas.add(sessao);
   }

    public void removeSessao(Sessao sessao){
        sessoesMinistradas.remove(sessao);
    }

    @Override
    public void exibirDetalhes(){
        System.out.printf("\nNome: %s \nEmail:%s \nCPF:%d \nArea de atuação:%s \nSessões Administradas:%d ", getNome(),
                getEmail(), getCpf(), areaDeAtuacao, sessoesMinistradas.size());
    }

    @Override
    public String toString() {
        return super.toString() +
                "areaDeAtuacao: '" + areaDeAtuacao + '\'' +
                ", sessoesMinistradas:" + sessoesMinistradas;
    }
}
