package presentation;

import model.JobCustom;

public class CommandController {

        private final JobScheduler jobScheduler;

        public CommandController(JobScheduler jobScheduler){
                this.jobScheduler = jobScheduler;
        }


        public CommandResponse doWithToken(Token token){
            switch (token.command()) {
                case ADD: 
                        JobCustom job = jobScheduler.add(Integer.parseInt(token.params()[0]));
                        System.out.println("\tSe añadió %s".formatted(job.toString()));
                        break;
                case PROCESS:
                        int processed = jobScheduler.process(Integer.parseInt(token.params()[0]));
                        logAction(processed, "\tSe procesaron %d elementos%n");
                        break;
                case COMMIT:
                        int commited = jobScheduler.commit();
                        logAction(commited, "\tSe confirmaron %d elementos%n");
                        break;
                case UNDO:
                        boolean undo = jobScheduler.undo();
                        if(undo) {
                                System.out.println("\tSe deshizo un elemento");
                        } else {
                                System.out.println("\tNada que deshacer");
                        }
                        break;
                case PRINT:
                        printState();
                        break;
                case HELP:
                        printInstructions();
                        break;
                case END: 
                        printState();
                        return CommandResponse.END;
            }
            return CommandResponse.OK;
        }


        private void logAction(int processed, String successTemplate){

                if(processed == 0){
                        System.out.println("\tNada que hacer");
                } else {
                        System.out.printf(successTemplate,processed);
                }
        }


        
        public static void printInstructions(){
                System.out.println("Examen U2 - Despacho express (ADD, PROCESS, COMMIT, UNDO1, PRINT, END, HELP)");
        }

        private void printState() {
                System.out.print("QUEUE (pendientes): ");
                jobScheduler.queue().print();
                System.out.print("STACK (procesando): ");
                jobScheduler.stack().print();
                System.out.println("BITACORA (confirmados): " + jobScheduler.bitacora().toString());
        }
    
}
