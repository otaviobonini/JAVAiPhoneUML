public class iPhone {

    private ReprodutorMusical reprodutor;
    private AparelhoTelefonico telefone;
    private NavegadorInternet navegador;

    public iPhone() {
        this.reprodutor = new ReprodutorMusical();
        this.telefone = new AparelhoTelefonico();
        this.navegador = new NavegadorInternet();
    }

    // Métodos do reprodutor musical
    public void selecionarMusica(String musica) {
        reprodutor.selecionarMusica(musica);
    }

    public void tocarMusica() {
        reprodutor.tocar();
    }

    public void pausarMusica() {
        reprodutor.pausar();
    }

    // Métodos do telefone
    public void ligar(String numero) {
        telefone.ligar(numero);
    }

    public void atender() {
        telefone.atender();
    }

    public void iniciarCorreioVoz() {
        telefone.iniciarCorreioVoz();
    }

    // Métodos do navegador
    public void exibirPagina(String url) {
        navegador.exibirPagina(url);
    }

    public void adicionarNovaAba() {
        navegador.adicionarNovaAba();
    }

    public void atualizarPagina() {
        navegador.atualizarPagina();
    }
}
