package presentation.exception;

public class CommandNotFoundException extends TokenizationException{

    public CommandNotFoundException(String misspelledCommand){
        super("Comando inválido: '%s'".formatted(misspelledCommand));
    }

}
