package presentation.exception;

public class ArgNotPositiveException extends TokenizationException{
    public ArgNotPositiveException(){
        super("El argumento debe ser un número positivo");
    }

}
