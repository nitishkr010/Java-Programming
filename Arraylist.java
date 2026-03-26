import java.util.ArrayList;
import java.util.Collection;
public class Arraylist {
    public static void main(String args[]){
        ArrayList<Integer> list =new ArrayList<Integer>();
        ArrayList<String> list1 = new ArrayList<String>();
        ArrayList<Boolean> list2 =new ArrayList<Boolean>();
        //add element;
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(5);
        list.add(1);
        list.add(6);
        list.add(9);
        list.add(5);
        System.out.println(list);
        // to get an elements
        int element = list.get(7);
        System.out.println(element);
        //add element in between
        list.add(3,6);
        System.out.println(list);
        // set element
        list.set(2,3);
        System.out.println(list);

  
  
  
  
    }


    
}
