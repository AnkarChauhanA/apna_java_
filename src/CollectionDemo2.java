import java.util.Stack;
import java.util.Vector;

public class CollectionDemo2{
    public static void main(String[] args) {
        Stack s= new Stack();
        //we cann add() or push
        s.push("deepak");
        s.push("amit");
        s.push(200);
        s.push(100.09);
        System.out.println(s);
        //[deepak, amit, 200, 100.09]

        //pop
        System.out.println(s.pop());
        System.out.println(s);
       // 100.09
        // [deepak, amit, 200]

        //peek
        System.out.println(s.peek());
        //200

        //search
        System.out.println(s.search("amit"));
        //2

        //empty
        System.out.println(s.empty());
    }
}
