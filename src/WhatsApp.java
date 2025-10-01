public record WhatsApp() implements Marketing {

    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Mensagem: '"+mensagem+"' transmitida para WhatsApp");
    }
}
