package presentation.exception;

public class ArgMissingException extends TokenizationException{

    public ArgMissingException(){
        super("Falta el argumento del comando");
    }

}
