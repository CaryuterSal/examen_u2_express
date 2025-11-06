package presentation;

import java.util.Scanner;

import CustomList.SinglyLinkedList;
import CustomQueue.ArrayQueue;
import CustomStack.ArrayStack;
import model.JobCustom;
import presentation.exception.TokenizationException;

public class CmdApp {

    private final CommandController commandController;

    public CmdApp(CommandController commandController){
        this.commandController = commandController;
    }

    public void run(){
        CommandController.printInstructions();
        try(Scanner sc = new Scanner(System.in)){
            while(true){
                String line = askCommandInput(sc);

                try{
                    Token commandToken = Tokenizer.parse(line);
                    CommandResponse response = commandController.doWithToken(commandToken);

                    if(response == CommandResponse.END) break;
                } catch(TokenizationException e){
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    private String askCommandInput(Scanner sc){
        System.out.print("(~)>");
        return sc.nextLine();
    }
    
}
