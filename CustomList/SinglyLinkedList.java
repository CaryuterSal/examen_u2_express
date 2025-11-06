package CustomList;
public class SinglyLinkedList<T> {

    Node<T> head;
    private int size;

    public void addLast(T data){
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            size = 1;
            return;
        }
        Node<T> current = head;
        while (current.next != null) current = current.next;
        current.next = newNode;
        size++;
    }

  

    public T removeLast() {
        if (head == null) return null;
        if (head.next == null) {
            T val = head.data;
            head = null;
            size = 0;
            return val;
        }
        Node<T> prev = head;
        while (prev.next != null && prev.next.next != null) {
            prev = prev.next;
        }
        T val = prev.next.data;
        prev.next = null;
        size--;
        return val;
    }

    public int size() { return size; }
    public boolean isEmpty(){ return size == 0; }

    public void printList(){
        Node<T> current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
        System.out.println("null");
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<T> cur = head;
        while (cur != null) {
            sb.append(cur.data);
            if (cur.next != null) sb.append(" -> ");
            cur = cur.next;
        }
        sb.append("]");
        return sb.toString();
    }
}
