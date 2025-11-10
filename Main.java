public class Main {
    public static void main(String[] args) {
        iPhone meuIphone = new iPhone();

        System.out.println("🎵 Testando reprodutor musical:");
        meuIphone.selecionarMusica("Bohemian Rhapsody");
        meuIphone.tocarMusica();
        meuIphone.pausarMusica();

        System.out.println("\n📞 Testando telefone:");
        meuIphone.ligar("48 99973-9786");
        meuIphone.atender();
        meuIphone.iniciarCorreioVoz();

        System.out.println("\n🌐 Testando navegador:");
        meuIphone.exibirPagina("https://www.google.com");
        meuIphone.adicionarNovaAba();
        meuIphone.atualizarPagina();
    }
}
