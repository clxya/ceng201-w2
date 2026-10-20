/**
 * DeleteMiddleDemo.java
 *
 * Tests deleting the middle node of a singly linked list.
 *
 * Name:        ______________________________
 * Student ID:  250444057
 * Date:        10/20/2026
 */

public class DeleteMiddleDemo {

    private Node head;

    public static void main(String[] args) {

        System.out.println("=== Delete Middle Node Demo ===");
        System.out.println();

        SinglyLinkedList list1 = new SinglyLinkedList();

        list1.add(1);
        list1.add(2);
        list1.add(3);
        list1.add(4);
        list1.add(5);

        System.out.println("List 1 org:");
        list1.display();
        System.out.println();

        list1.deleteMiddle();
        System.out.println("List1 after deleting middle");
        list1.display();
        System.out.println();



        SinglyLinkedList list2 = new SinglyLinkedList();

        list2.add(10);
        list2.add(20);
        list2.add(30);
        list2.add(40);
        list2.add(50);
        list2.add(60);


        System.out.println("list2 org");
        list2.display();
        System.out.println();

        list2.deleteMiddle();
        System.out.println("list2 after deleting middle");
        list2.display();
        System.out.println();


        SinglyLinkedList list3 = new SinglyLinkedList();

        list3.add(999);

        System.out.println("list3 org");
        list3.display();
        System.out.println();


        list3.deleteMiddle();

        System.out.println("list3 after deleting middle");

        list3.display();




    }
}