package br.edu.refactoring.classes.singleton;

public class ConfiguracaoSistema {

    private static ConfiguracaoSistema instancia;

    private String urlBanco;
    private String nomeAplicacao;
    private String ambienteExecucao;
    private String chaveApi;

    private ConfiguracaoSistema() {
        urlBanco = "jdbc:h2:mem:testdb";
        nomeAplicacao = "Sistema Refactoring";
        ambienteExecucao = "Desenvolvimento";
        chaveApi = "ABC123XYZ";
    }

    public static ConfiguracaoSistema getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracaoSistema();
        }
        return instancia;
    }

    public String getUrlBanco() {
        return urlBanco;
    }

    public String getNomeAplicacao() {
        return nomeAplicacao;
    }

    public String getAmbienteExecucao() {
        return ambienteExecucao;
    }

    public String getChaveApi() {
        return chaveApi;
    }
}