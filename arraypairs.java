import java.util.*;
public class arraypairs {
    public static void Pairsarry(int numbers[]){
       for(int i=0;i<numbers.length;i++){
        int curr=numbers[i];
        for(int j=i+1;j<numbers.length;j++){
            System.out.print("("+curr+","+numbers[i]+")");
        }
        System.out.println();
       }
    }
    public static void main(String arg[]){
        int numbers[]={2,4,3,5,2,4};
        Pairsarry(numbers);
    }
    
}
