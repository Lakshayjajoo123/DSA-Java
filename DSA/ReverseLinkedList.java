import java.util.Scanner;

class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}
public class ReverseLinkedList {
    static Node insert(Node head,int value){
        Node node = new Node(value);
        if(head == null){
            return node;
        }
        Node temp = head;
        while(temp.next != null){
            temp= temp.next;
        }
        temp.next= node;
        return head;
    }
    static Node reverse(Node head){
        Node prev = null;
        Node curr = head;
        while(curr != null){
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
    static void display(Node head){
        while(head!=null){
            System.out.print(head.data + " ");
            head = head.next;
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Node head = null;
        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            head = insert(head, x);
        }
        System.out.println("Original Linked List:");
        display(head);
        head = reverse(head);
        System.out.println("\nReversed Linked List:");
        display(head);
    }
}
