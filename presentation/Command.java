package presentation;

import presentation.exception.CommandNotFoundException;

public enum Command {
    ADD, PROCESS, COMMIT, UNDO, PRINT, END, HELP;

    public static Command fromString(String value) throws CommandNotFoundException{
        for(Command command: values()){
            if(command.name().toLowerCase().equals(value.toLowerCase())){
                return command;
            }
        }
        throw new CommandNotFoundException(value);
    }
}
