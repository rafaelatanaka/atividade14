package br.edu.refactoring.classes.singleton;

public class ConexaoBanco {

    private static ConexaoBanco instancia;

    private ConexaoBanco() {
    }

    public static ConexaoBanco getInstance() {
        if (instancia == null) {
            instancia = new ConexaoBanco();
        }
        return instancia;
    }

    public void conectar() {
        System.out.println("Conectado ao banco de dados.");
    }

    public void executarComando(String comando) {
        System.out.println("Executando comando: " + comando);
    }

    public void desconectar() {
        System.out.println("Desconectado do banco de dados.");
    }
}