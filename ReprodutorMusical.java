class ReprodutorMusical {
    private String musicaAtual;
    private boolean tocando;

    public ReprodutorMusical() {
        this.musicaAtual = "";
        this.tocando = false;
    }

    public void selecionarMusica(String musica) {
        this.musicaAtual = musica;
        System.out.println("Música selecionada: " + musicaAtual);
    }

    public void tocar() {
        if (musicaAtual.isEmpty()) {
            System.out.println("Nenhuma música selecionada.");
        } else {
            tocando = true;
            System.out.println("Tocando: " + musicaAtual);
        }
    }

    public void pausar() {
        if (tocando) {
            tocando = false;
            System.out.println("Música pausada: " + musicaAtual);
        } else {
            System.out.println("Nenhuma música está tocando.");
        }
    }

    // Getters opcionais
    public String getMusicaAtual() {
        return musicaAtual;
    }

    public boolean isTocando() {
        return tocando;
    }


    public interface ReprodutorMusicalInterface {
    void tocar();
    void pausar();
    void selecionarMusica(String musica);
}
}
