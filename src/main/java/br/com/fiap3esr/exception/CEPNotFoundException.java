package br.com.fiap3esr.exception;

public class CEPNotFoundException extends RuntimeException {
    public CEPNotFoundException(String message) {
      super(message);
    }
    public CEPNotFoundException(String message, Throwable cause){
      super(message,cause);
    }
}
