package Exercicio;

public class EmailNotificador implements Notificador {

    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Notificação de e-mail");
        System.out.println("Mensagem: " + mensagem);
    }
}
