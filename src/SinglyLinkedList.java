/**
 * SinglyLinkedList.java
 *
 * Represents a singly linked list.
 *
 * Your Name:        ______________________________
 * Your Student ID:  ______________________________
 * Your Date:        ______________________________
 */

public class SinglyLinkedList {

    // Instance variable

    private Node head;

    // Constructor
    public SinglyLinkedList() {
        this.head = null;
    }
    // use it from Exercise 1
    // Add a node to the end of the list
    public void add(int data) {
         Node newNode = new Node(data);
         if (this.head == null) {
             this.head = newNode;
         }
         else{
             Node temp = head;
             while (temp.next != null){
                 temp = temp.next;
             }
             temp.next = newNode;
         }


    }

    // use it from Exercise 1
    // Display the linked list
    public void display() {
        Node temp = head;
        while (temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    // -------------------------------------------------------
    // Delete the middle node
    public void deleteMiddle() {
        if (head == null||head.next == null) {
            head = null;
            return;
        }
        int count = 0;
        Node temp = head;
        while (temp != null){
            count++;
            temp = temp.next;
            //System.out.println(count);
        }

        int MidIntex = count/2;
        Node prev = null;
        Node curr = head;
        for (int i = 0; i<MidIntex; i++){
            prev = curr;
            curr = curr.next;
        }
        prev.next = curr.next;

        // TODO:
        // Step 1: Count the total number of nodes.
        // Step 2: Find the node before the middle node.
        //         Then change its next reference so that
        //         the middle node is removed from the list.
        //
        // Remember:
        // - For an odd number of nodes, delete the middle.
        // - For an even number of nodes, delete the SECOND middle.
        // - If there is only one node, the list becomes empty.
    }

    // Get the head
    public Node getHead() {
        return head;
    }
}
