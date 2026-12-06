public class main{
    public static void main(String[]args){
        DLL dll=new DLL();
        dll.insertAtFirst(2);
        dll.insertAtFirst(3);
        dll.insertAtFirst(4);
        dll.insertAtLast(5);
        dll.insertAtFirst(1);
        dll.disply();
        dll.insertinbetween(5, 2);
        dll.disply();
    }
}