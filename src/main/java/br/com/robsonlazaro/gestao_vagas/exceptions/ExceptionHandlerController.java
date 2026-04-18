package br.com.robsonlazaro.gestao_vagas.exceptions;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
iomport org.springframework.web.bind.

@ControllerAdvice
public class ExceptionHandler extends RuntimeException {

    @ExceptionHandler(MethodArgumentNotValidException)
    public void handleMethodArgumentNotValidException(MethodArgumentNotValidException e){

    }

    public ExceptionHandler(String message) {

        super(message);
    }
}
