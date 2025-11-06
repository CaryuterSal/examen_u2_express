import CustomList.SinglyLinkedList;
import CustomQueue.ArrayQueue;
import CustomStack.ArrayStack;
import java.util.Scanner;
import model.JobCustom;
import presentation.CmdApp;
import presentation.CommandController;
import presentation.JobScheduler;

public class AppPromptExam {

    public static void main(String[] args) {
        JobScheduler jobScheduler = new JobScheduler();
        CommandController commandController = new CommandController(jobScheduler);
        CmdApp cmdApp = new CmdApp(commandController);

        cmdApp.run();
    }
}
