
import java.util.Scanner;


public class Implementation {
    public Implementation(){

    }
    private static class Node{
        int val;
        Node left;
        Node right;

        public Node(int val){
            // this.left=left;
            // this.right=right;
            this.val=val;
        }
    }

    private Node root;

    public void populate(Scanner sc){
        System.out.println("Enter the rooot node=");
        int value=sc.nextInt();
        root=new Node(value);
        populate(sc,root);
    }

    void populate(Scanner sc,Node node){
        
    }

    public static void main(String[] args) {
        
    }
}
