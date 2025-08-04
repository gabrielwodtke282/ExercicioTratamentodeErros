package Entities;

import exceptions.DadoDuplicadoException;
import exceptions.DadosInvalidosException;

import java.util.HashSet;

public class Local {
    private String nome;
    private int capacidadeMaxima;

    public Local(int capacidadeMaxima, String nome) throws DadosInvalidosException {
        if(nome.isBlank()){
            throw new DadosInvalidosException("O nome inserido é invalido!");
        }
        else if(capacidadeMaxima <= 0) {
            throw new DadosInvalidosException("Capacidade maxima invalida");
        }
        else{
            this.capacidadeMaxima = capacidadeMaxima;
            this.nome = nome;
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCapacidadeMaxima() {
        return capacidadeMaxima;
    }

    public void setCapacidadeMaxima(int capacidadeMaxima) throws DadosInvalidosException {
        if(capacidadeMaxima > 0){
            this.capacidadeMaxima = capacidadeMaxima;
        }else{
            throw new DadosInvalidosException("Capacidade maxima invalida");
        }

    }

    @Override
    public String toString() {
        return "Nome: " + nome + "\nCapacidade maxima: " + capacidadeMaxima;
    }
}
