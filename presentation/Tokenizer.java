package presentation;

import java.util.Arrays;

import presentation.exception.ArgMissingException;
import presentation.exception.ArgNotIntegerException;
import presentation.exception.ArgNotPositiveException;
import presentation.exception.CommandNotFoundException;

public class Tokenizer {
    
    public static Token parse(String input) throws ArgMissingException, ArgNotIntegerException, ArgNotPositiveException, CommandNotFoundException{
        String[] parts = input.split("\\s+");
        Command command = Command.fromString(parts[0]);

        if(command == Command.ADD || command == Command.PROCESS || command == Command.ADD){
            if(parts.length == 1){
                throw new ArgMissingException();
            }

            try{

                int parsedParam = Integer.parseInt(parts[1]);
                if(parsedParam <= 0) throw new ArgNotPositiveException();

            } catch(NumberFormatException e){
                throw new ArgNotIntegerException();
            }

            return new Token(command, Arrays.copyOfRange(parts, 1, parts.length));
        }

        return new Token(command, new String[]{});
    }
}
