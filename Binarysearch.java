import java.util.*;
public class Binarysearch {
    public static int Binarysearch(int numbers[],int key){
        int start=0,end=numbers.length-1;
        while(start<=end){
            int mid=(start+end)/2;
            if(numbers[mid]==key){
                return mid;
            }
            if(numbers[mid]<key){
                start=mid+1;
            }else{
                end=mid-1;
            }

        }
        return -1;
    }
    public static void main(String arg[]){
        int numbers[]={1,4,5,9,10,7,6};
        int key =6;
        System.out.println("index is "+ Binarysearch(numbers,key));
    }
    
}
