import java.util.*;
public class reversearaay {
    public static void ReverseA(int numbers[]){
        int first =0,last=numbers.length-1;
        while(first<last){
        int temp=numbers[first];
        numbers[first]=numbers[last];
        numbers[last]=temp;
        first++;
        last--;
        }
    }
    public static void main(String arg[]){
        int numbers[]={2,4,6,9,0,5,7,8,8,5,9};
        ReverseA(numbers);
        for(int i=0;i<numbers.length;i++){
            System.out.print(numbers[i]+" ");
        }
        System.out.println();
    }
    
}
