package atividade;

class Grupo7_SingletonConfig {
    private static Grupo7_SingletonConfig instancia;
    //ANTES
    /*public String ambiente = "dev";
    public int timeoutMs = 3000;
    public String urlApi = "http://localhost:8080";*/

    //DEPOIS
    private Ambiente ambiente;
    private int timeoutMs;
    private String urlApi;

    public static Grupo7_SingletonConfig getInstancia() {
        return instancia;
    }

    public Ambiente getAmbiente() {
        return ambiente;
    }

    public int getTimeoutMs() {
        return timeoutMs;
    }

    public String getUrlApi() {
        return urlApi;
    }

    private Grupo7_SingletonConfig() {}
    public static Grupo7_SingletonConfig get() {
        if (instancia == null) {
            instancia = new Grupo7_SingletonConfig();
        }
        return instancia;
    }
    //ANTES
    /*public void aplicarModoProducao(boolean forcar) {
        if (forcar || "prod".equals(ambiente)) {
            ambiente = "prod";
            timeoutMs = 10000;
            urlApi = "https://api.minhaempresa.com";
            System.out.println("Config em PRODUÇÃO");
        }
    }*/
    //DEPOIS
    public void aplicarModoProducao(boolean forcar) {
        if (forcar || ambiente == Ambiente.PROD) {
            configurarProducao();
            System.out.println("Config em PRODUÇÃO");
        }
    }
    private void configurarProducao() {
        this.ambiente = Ambiente.PROD;
        this.timeoutMs = 10000;
        this.urlApi = "https://api.minhaempresa.com";
    }

    public static void main(String[] args) {
        Grupo7_SingletonConfig cfg = Grupo7_SingletonConfig.get();

        //ANTES
        //System.out.println(cfg.ambiente + " -> " + cfg.urlApi);
        //DEPOIS
        System.out.println(cfg.getAmbiente() + " -> " + cfg.getUrlApi());

        cfg.aplicarModoProducao(true);

        //ANTES
        //System.out.println(cfg.ambiente + " -> " + cfg.urlApi);
        //DEPOIS
        System.out.println(cfg.getAmbiente() + " -> " + cfg.getUrlApi());

    }
}