import java.util.*;
public class factorial1 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int i,fact=1;
        System.out.println("Enter any number");
        int num =sc.nextInt();
        for(i=1;i<=num;i++){
            fact=fact*i;
        }
        System.out.println("factorial of"+num+"is:"+fact);
    
    }
    
}
