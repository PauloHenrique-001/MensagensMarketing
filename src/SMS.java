public record SMS() implements Marketing {

    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Mensagem: '"+mensagem+"' transmitida para SMS");
    }
}
