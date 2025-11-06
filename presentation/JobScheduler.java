package presentation;


import CustomList.SinglyLinkedList;
import CustomQueue.ArrayQueue;
import CustomStack.ArrayStack;
import model.JobCustom;

public class JobScheduler {
    
    
    private final ArrayQueue<JobCustom> queue = new ArrayQueue<>();
    private final ArrayStack<JobCustom> stack = new ArrayStack<>();
    private final SinglyLinkedList<JobCustom> bitacora = new SinglyLinkedList<>();

    public JobCustom add(int id){
        JobCustom job = new JobCustom(id);
        queue.offer(job);
        return job;
    }

    public int process(int quantity){
        int current = 0;
        while(!queue.isEmpty() && current < quantity){

            JobCustom job = queue.poll();
            stack.push(job);
            current++;
        }
        return current;
    }

    public boolean undo(){
        JobCustom job = bitacora.removeLast();
        if(job == null) return false;

        queue.offerFront(job);
        return true;
    }

    public int commit(){
        int commited = 0;
         while(!stack.isEmpty()){

            JobCustom job = stack.pop();
            bitacora.addLast(job);
            commited++;
        }
        return commited;
    }

    public ArrayQueue<JobCustom> queue(){
        return queue;
    }

    public ArrayStack<JobCustom> stack(){
        return stack;
    }

    public SinglyLinkedList<JobCustom> bitacora(){
        return bitacora;
    }
}
