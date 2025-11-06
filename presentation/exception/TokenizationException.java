package presentation.exception;

public class TokenizationException extends Exception {
    public TokenizationException(String message){
        super("\tERROR: " + message);
    }
}