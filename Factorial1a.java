import java.util.*;
public class Factorial1a {
    public static void main(String args[]){
        int i,fact=1;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any positive integer number :");
        int number = sc.nextInt();

        for(i=1;i<=number;i++){
            fact = fact*i;
        }
        System.out.println("Factorial of "+number+" is :" +fact);
    }
    
}
