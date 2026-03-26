import java.util.*;
public class largestarray {
    public static int Getlargest(int numbers[]){
        int largest=Integer.MIN_VALUE;
        for(int i=0;i<numbers.length;i++){
            if(largest<numbers[i]){
                largest=numbers[i];
            }
        }
        return largest;
    }
    public static void main(String arg[]){
        int numbers[]={1,2,4,5,6,3,7};
        System.out.println("the largest valu of "+Getlargest(numbers));
    }
    
}
