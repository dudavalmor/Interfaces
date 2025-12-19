package Exercicio;

public class WhatsappNotificador implements Notificador{
    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Notificação de whatsapp");
        System.out.println("Mensagem: " + mensagem);
    }
}
