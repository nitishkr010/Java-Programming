import java.util.*;
public class greatestofthree1 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three numbers:");

       double num1=sc.nextDouble();
       double num2=sc.nextDouble();
       double num3=sc.nextDouble();
       double greatest =num1;
       if(num2>greatest){
        greatest=num2;
       }
       if(num3>greatest){
        greatest=num3;
       }
       System.out.println("The greatest number is: "+greatest);

        
    }
    
}
