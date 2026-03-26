import java.util.*;
public class linearsearch {
public static int linearsearc(int number[],int key){
    for(int i=0;i<number.length;i++){
        if(number[i]==key){
            return i;
        }
    }
    return -1;
}
 public static void main(String arg[]){
        int number[]={1,2,3,4,10,56,34,35};
        int key=35;
        int index =linearsearc(number,key);
        if(index==-1){
            System.out.println("key is not found");
        }else{
            System.out.println("index: "+index);
        }
    }
    
}
