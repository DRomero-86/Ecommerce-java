package com.techlab.excepciones;

public class IdNoEncontradaException extends RuntimeException {
    public IdNoEncontradaException(int id) {
        super("no se encontro la id: "+ id);
    }
}
