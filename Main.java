
public class Main {
    public static void main(String[] args) {
       DoublyLinkedList doublyLinkedList = new DoublyLinkedList();

       //add
       doublyLinkedList.add(1);
       doublyLinkedList.add(2);
       doublyLinkedList.add(3);

       //remove
       doublyLinkedList.remove(2);

       //search
        doublyLinkedList.search(1);
        doublyLinkedList.search(4);

       //print
       doublyLinkedList.forward();
    }
}