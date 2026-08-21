package org.skypro.skyshop.model.exception;

public class NoSuchProductException extends RuntimeException{
    public NoSuchProductException(String string) {
        super("Данный товар не найден");
    }


}
