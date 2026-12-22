import java.util.Scanner;

class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}
public class CycleLinkedList {
    static Node insert(Node head,int data){
        Node node = new Node(data);
        if(head == null){
            node.next = node;
            return node;
        }
        Node temp = head;
        while(temp.next != head){
            temp = temp.next;
        }
        temp.next = node;
        node.next = head;
        return head;
    }
    static boolean Cycle(Node head){
        if (head == null) {
            return false;
        }
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                return true;
            }
        }
        return false;
    } 
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Node head = null;
        System.out.println("Enter number of nodes: ");
        int n = sc.nextInt();
         System.out.println("Enter elements:");
        for(int i =0;i<n;i++){
            int x = sc.nextInt();
            head = insert(head,x);
        }
        System.out.println("Cycle detected(True/False) : " + Cycle(head));
    }
}
