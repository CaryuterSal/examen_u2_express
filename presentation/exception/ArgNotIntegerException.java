package presentation.exception;

public class ArgNotIntegerException extends TokenizationException{
    public ArgNotIntegerException(){
        super("El argumento debe ser un número entero");
    }

}
