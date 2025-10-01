public class Main {
    public static void main(String[] args) {

        Marketing sms = new SMS();
        Marketing email = new Email();
        Marketing whatsApp = new WhatsApp();
        Marketing redes = new RedesSociais();

        String mensagem = "Novo carro 0 KM por R$ 60.000,00";

        sms.enviarMensagem(mensagem);
        email.enviarMensagem(mensagem);
        whatsApp.enviarMensagem(mensagem);
        redes.enviarMensagem(mensagem);

        // Lambda
        Marketing marketing = System.out::println;
        marketing.enviarMensagem(mensagem);

    }
}
