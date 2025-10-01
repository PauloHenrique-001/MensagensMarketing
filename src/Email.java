public record Email() implements Marketing {

    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Mensagem: '"+mensagem+"' transmitida para Email");
    }
}
