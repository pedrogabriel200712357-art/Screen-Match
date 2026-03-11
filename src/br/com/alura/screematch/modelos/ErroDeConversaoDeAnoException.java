package br.com.alura.screematch.modelos;

public class ErroDeConversaoDeAnoException extends Throwable {
    private String mensagem;

    public ErroDeConversaoDeAnoException(String s) {
        this.mensagem = mensagem;
    }

    @Override
    public String getMessage() {
        return this.mensagem;
    }
}
