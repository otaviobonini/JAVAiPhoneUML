public class AparelhoTelefonico {
    


public AparelhoTelefonico(){

}

public void ligar(String numero){
    System.out.println("Ligando..." + numero);
}

public void atender(){
    System.out.println("Atendendo a ligação...");
}

public void iniciarCorreioVoz(){
    System.out.println("Iniciando correio de voz...");
}


public interface AparelhoTelefonicoInterface {
    void ligar(String numero);
    void atender();
    void iniciarCorreioVoz();}
}