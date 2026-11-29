package br.com.starlog.exception;

// RN02: checked exception, deve ser repassada via super(mensagem)
public class CapacidadeExcedidaException extends Exception {

    public CapacidadeExcedidaException(String mensagem) {
        super(mensagem);
    }
}
