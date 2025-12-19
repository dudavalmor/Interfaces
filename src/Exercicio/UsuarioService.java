package Exercicio;

public class UsuarioService {

    private final Notificador notificador;
    private String nome;

    public UsuarioService(Notificador notificador) {
        this.notificador = notificador;
    }

    public void registrar(String nome){
        System.out.println("\nUsuário " + nome + " registrado");
        notificador.enviarMensagem("Bem vindo " + nome + "!");
    }
}
