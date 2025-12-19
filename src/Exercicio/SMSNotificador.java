package Exercicio;

public class SMSNotificador implements Notificador{
    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Notificação de SMS");
        System.out.println("Mensagem: " + mensagem);
    }
}
