
import java.util.LinkedList;

public class ArrayListDemo1 {
    public static void main(String[] args){
      //object create kr keta hu
        LinkedList ll= new LinkedList();


        //add kr leta  hu eements k
        //it can store in index voise
        //it can store heterogenious
        ll.add("deepak");
        ll.add("rahul");
        ll.add(105);
        ll.add(124.7);
        System.out.println(ll);

        //duplicate allow
        ll.add("deepak");
        ll.add("deepak");
        System.out.println(ll);


        //multiple null value
        ll.add(null);
        ll.add(null);
        System.out.println(ll);

        //folow insertion order
        System.out.println(ll);

        //not folow sorting order
        //[5,4,3,2,1] no sorted [5,4,3,2,1]

        //ll are not synchrolize--method nhi hai synchron()



     



    }
}
