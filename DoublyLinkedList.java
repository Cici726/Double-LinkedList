public class DoublyLinkedList {
    private Node head;
    private Node tail;

    public void add(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    public boolean remove(int data) {
        if (head == null) {
            return false;
        }

        Node curr = head;
        while (curr != null) {
            if(curr.data == data) {
                if (curr == head) {
                    head = head.next;
                    if(head != null) {
                        head.prev = null;
                    }
                    else {
                        tail = null;
                    }
                }

                else if(curr == tail){
                    tail = tail.prev;
                    tail.next = null;
                }

                else{
                    curr.prev.next = curr.next;
                    curr.next.prev = curr.prev;
                }
                return true;
            }
            curr = curr.next;
        }
        return false;
    }

    public void search(int data){
        Node curr = head;
        while(curr != null){
            if (curr.data == data){
                System.out.println("found it");
                return;
            }
            curr = curr.next;
        }
        System.out.println("It's not here");
    }

    public void forward(){
        Node curr = head;
        while(curr != null){
            System.out.print(curr.data + " ");
            curr = curr.next;
        }
        System.out.println();
    }

}
