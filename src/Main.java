import Entities.*;
import com.sun.security.jgss.GSSUtil;
import exceptions.*;

import java.util.Scanner;

public class Main {
    static GerenciadordePessoas gP = new GerenciadordePessoas();
    static GerenciadorSessoes gS = new GerenciadorSessoes();
    static GerenciadorEventos gE = new GerenciadorEventos();
    static GerenciadorLocais gL = new GerenciadorLocais();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        menuPrincipal();
    }

    public static void menuPrincipal() {
        System.out.println("***SISTEMA DE GERENCIMANENTO DE EVENTOS***");
        System.out.print("\n1) Gerenciar Pessoas\n" +
                "2) Gerenciar Locais\n" +
                "3) Gerenciar Eventos\n" +
                "4) Gerenciar Sessões\n" +
                "5) Sair \nDigite sua escolha: ");
        while(true) {
        int escolha = sc.nextInt();
            switch (escolha) {
                case (5):
                    System.exit(0);
                    break;
                case (1):
                    menuGerenciarPessoas();
                    break;
                case (2):
                    menuGerenciarLocais();
                    break;
                case (3):
                    menuGerenciarEventos();
                    break;
                case (4):
                    menuGerenciarSessoes();
                    break;
                default:
                    break;
            }
        }
    }

    public static void menuGerenciarPessoas() {
        System.out.println("1) Cadastrar Pessoa\n2) Buscar Pessoa\n3) Listar Todas as Pessoas\n" +
                "4) Voltar (para Menu Principal) \nInsira sua escolha: ");
        int escolha = sc.nextInt();
        try {
            switch (escolha) {
                case (1):
                    System.out.println("1) Cadastrar Palestrante\n2) Cadastrar Participante\n3) Voltar");
                    int segundaEscolha = sc.nextInt();
                    submenuCadastroPessoas(segundaEscolha);
                    break;
                case (2):
                    System.out.print("Insira o cpf da pessoa que deseja buscar: ");
                    long cpf = sc.nextLong();
                    System.out.println(gP.buscarPessoa(cpf));
                    break;
                case (3):
                    gP.listarPessoas();
                    break;
                default:
                    break;
            }}
            catch(NaoEncontradoException e){
                System.out.println("Erro pessoa não encontrada: " + e.getMessage());
            }
        menuPrincipal();
        }


    public static void submenuCadastroPessoas(int escolha) {
        System.out.print("Digite o CPF: ");
        long cpf = sc.nextLong();
        System.out.print("Digite seu nome:");
        String nome = sc.next();
        System.out.print("Digite seu email: ");
        String email = sc.next();

        try {
            switch (escolha) {
                case (1):
                    System.out.print("Digite a area de atuação");
                    String area = sc.next();
                    gP.cadastrarPalestrante(cpf, nome, email, area);
                    break;
                case (2):
                    System.out.print("Digite a empresa: ");
                    String empresa = sc.next();
                    gP.cadastrarParticipante(cpf, nome, email, empresa);
                    break;
                default:
                    break;
            }
        } catch (DadoDuplicadoException | DadosInvalidosException e) {
            System.out.println("Erro cadastrando pessoa: " + e.getMessage());
        }
        menuPrincipal();
    }


    public static void menuGerenciarLocais() {
        System.out.println("1) Cadastrar Local \n2) Buscar Local \n3) Listar Todos os Locais " +
                "\n4) Voltar (para Menu Principal)\n>");
        int escolha = sc.nextInt();
        sc.nextLine();
        switch(escolha){
            case(1):
                System.out.print("\nNome do local: ");
                String nome = sc.nextLine();
                System.out.print("Capacidade maxima: ");
                int capacidadeMaxima = sc.nextInt();
                try{
                    gL.CadastrarLocal(capacidadeMaxima, nome);
                }
                catch(DadosInvalidosException | DadoDuplicadoException e){
                    System.out.println("Erro cadastrando local: " + e.getMessage());
                }
                break;
            case(2):
                try {
                    System.out.print("\nNome do local: ");
                    String nomePesquisa = sc.nextLine();
                    System.out.println(gL.buscarLocalPorNome(nomePesquisa));
                }
                catch(NaoEncontradoException e){
                    System.out.println("Erro: local não encontrado " + e.getMessage());
                }
                break;
            case(3):
                gL.listarLocais();
                break;
            default:
                break;
        }
        menuPrincipal();


    }

    public static void menuGerenciarEventos(){
        System.out.println("\n1) Cadastrar Evento \n2) Remover Evento \n3) Buscar Evento \n4) Listar Todos os Eventos " +
                "\n5) Voltar (para Menu Principal) \n>");
        int escolha = sc.nextInt();
        switch(escolha){
            case(1):
                try {
                    System.out.println("Insira o codigo: ");
                    String cod = sc.next();
                    System.out.println("Insira o nome: ");
                    String nome = sc.next();
                    gE.cadastrarEvento(cod, nome);
                }
                catch(DadoDuplicadoException | DadosInvalidosException e){
                    System.out.println("Erro: " + e.getMessage());
                }
                break;
            case(2):
                try {
                    System.out.println("Insira o codigo do evento: ");
                    String codigoRemovido = sc.next();
                    gE.removerEvento(codigoRemovido);
                }
                catch(NaoEncontradoException e){
                    System.out.println("Erro: " + e.getMessage());
                }
                break;
            case(3):
                try{
                    System.out.println("Insira o codigo do evento: ");
                    String codigoBuscado = sc.next();
                    gE.buscarEvento(codigoBuscado);
                }
                catch(NaoEncontradoException e){
                    System.out.println("Erro: " + e.getMessage());
                }
                break;
            case(4):
                gE.listarEventos();
                break;
            default:
                break;
        }
        menuPrincipal();
    }

    public static void menuGerenciarSessoes(){
        System.out.println("\n1) Cadastrar Sessão \n2) Remover Sessão \n3) Inscrever/Desinscrever " +
                "Participante em Sessão \n4) Buscar Sessão \n5) Listar Todas as Sessões \n6) Voltar (para Menu Principal)");
        int escolha = sc.nextInt();
        switch (escolha){
            case(1):
                try {
                    System.out.print("Insira o codigo da sessao: ");
                    String codigo = sc.next();
                    sc.nextLine();
                    System.out.print("Insira o titulo da sessao: ");
                    String titulo = sc.nextLine();
                    System.out.println("Insira a data: ");
                    String data = sc.next();
                    System.out.print("Insira a hora: ");
                    String hora = sc.next();
                    System.out.print("Insira o cpf do palestrante: ");
                    Palestrante palestrante = (Palestrante) gP.buscarPessoa(sc.nextLong());
                    sc.nextLine();
                    System.out.print("Insira o nome do Local: ");
                    Local local = gL.buscarLocalPorNome(sc.nextLine());
                    gS.CadastrarSessao(codigo, titulo, data, hora, palestrante, local);
                }
                catch(NaoEncontradoException | DadosInvalidosException | DadoDuplicadoException | VinculoInvalidoException e){
                    System.out.println("Erro: " + e.getMessage());
                }
                break;
            case(2):
                try {
                    System.out.print("Insira o codigo da sessão: ");
                    String codigo = sc.next();
                    gS.removerSessao(codigo);
                }
                catch(NaoEncontradoException e){
                    System.out.println("Erro: " + e.getMessage());
                }
                break;
            case(3):
                try {
                    submenuInscricaoParticipante();
                }
                catch(NaoEncontradoException | CapacidadeExcedidaException | DadosInvalidosException e){
                    System.out.println("Erro: " + e.getMessage());
                }
                break;
            case(4):
                try {
                    System.out.print("\n\nInsira o código da sessao que deseja cadastrar o participante: ");
                    System.out.println(gS.buscarSessao(sc.next()));
                }
                catch(NaoEncontradoException e){
                    System.out.println("Erro: " + e.getMessage());
                }
                break;
            case(5):
                gS.listarSessao();
                break;
            default:
                break;

        }
        menuPrincipal();
    }

    public static void submenuInscricaoParticipante() throws NaoEncontradoException,
            CapacidadeExcedidaException, DadosInvalidosException {
        System.out.println("1) Inscrever Participante em Sessão \n2) Desinscrever Participante de Sessão " +
                "\n3) Voltar \n>");
        int escolha = sc.nextInt();
        switch(escolha){
            case(1):
                gS.listarSessao();
                System.out.print("\n\nInsira o código da sessao que deseja cadastrar o participante: ");
                Sessao sessao = gS.buscarSessao(sc.next());
                gP.listarPessoas();
                System.out.print("\n\nInsira o cpf do participante: ");
                Participante participante = (Participante) gP.buscarPessoa(sc.nextLong());
                gS.inscreverparticipante(sessao, participante);
                break;
            case(2):
                System.out.print("\n\nInsira o código da sessao que deseja cadastrar o participante: ");
                Sessao sessaoProcurada = gS.buscarSessao(sc.next());
                System.out.print("\n\nInsira o cpf do participante: ");
                Participante participanteEliminado = (Participante) gP.buscarPessoa(sc.nextLong());
                gS.desinscreverParticipante(sessaoProcurada, participanteEliminado);
                break;
            default:
                break;
        }
        menuPrincipal();
    }

}