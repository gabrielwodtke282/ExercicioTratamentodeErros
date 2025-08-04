package Entities;

import exceptions.DadoDuplicadoException;
import exceptions.DadosInvalidosException;
import exceptions.NaoEncontradoException;

import java.util.ArrayList;
import java.util.HashSet;

public class GerenciadorLocais {
    private ArrayList<Local> todosLocais;
    private HashSet<String> listaNomes;

    public GerenciadorLocais(){
        this.todosLocais = new ArrayList<>();
        this.listaNomes = new HashSet<>();
    }

    public void CadastrarLocal(int capacidadeMaxima, String nome)
            throws DadoDuplicadoException, DadosInvalidosException {
        if(listaNomes.contains(nome)){
            throw new DadoDuplicadoException("O nome de local ja existe");
        }
        Local local = new Local(capacidadeMaxima, nome);
        listaNomes.add(nome);
        todosLocais.add(local);
        System.out.println("Local inserido com sucesso! ");


    }

    public Local buscarLocalPorNome(String nome) throws NaoEncontradoException {
        for(Local l : todosLocais){
            if(l.getNome().equals(nome)){
                return l;
            }
        }
        throw new NaoEncontradoException("O local não foi encontrado! ");
    }

    public void removerLocal(String nome){
        for(Local l : todosLocais){
            if(l.getNome().equals(nome)){
                todosLocais.remove(l);
            }
        }
    }

    public void listarLocais(){
        for(Local l : todosLocais){
            System.out.println(l);
        }
    }
}
