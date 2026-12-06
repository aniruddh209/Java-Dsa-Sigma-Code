public class main{
    public static void main(String[]args){
        SLL d1=new SLL();
        d1.insertFirst(4);
        d1.insertFirst(4);
        d1.insertFirst(3);
        d1.insertFirst(2);
        d1.insertFirst(1);
        d1.insertatlast(6);
        d1.insertFirst(9);
        d1.insertMiddle(67,3);
        // d1.disply();
        // d1.removeFirst();
        // d1.disply();
        // d1.removeLast();
        d1.removebetween(3);
        d1.disply();
        
    }
}
