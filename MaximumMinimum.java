import java.util.*;
import java.util.ArrayList;
public class MaximumMinimum {
    public static void main(String args[]){
        int num[]={6,-1,-2,-3,0,1,2,3,4};
        Arrays.sort(num);
        System.out.println("Minimum= "+num[0]);
        System.out.println("Maximum= "+num[num.length-1]);
    }
    
}
