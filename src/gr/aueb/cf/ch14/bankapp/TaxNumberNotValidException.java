package gr.aueb.cf.ch14.bankapp;

public class TaxNumberNotValidException extends Exception {

    public TaxNumberNotValidException(String message) {
        super(message);
    }
}
