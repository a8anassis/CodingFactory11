package gr.aueb.cf.ch14.bankapp;

public class TaxNumberNotValidException extends RuntimeException {

    public TaxNumberNotValidException(String message) {
        super(message);
    }
}
