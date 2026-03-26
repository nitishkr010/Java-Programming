import java.util.*;
public class Fibonacci{
    public static void main(String args[]){
        int n ,i,a=0,b=0,c=1;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n ");
        n=sc.nextInt();
        System.out.println("Fibonacci series: ");
        for(i=1;i<=n;i++){
            a=b;
            b=c;
            c=a+b;
            System.out.println(a+" ");
        }
        }
    }

    
    
    


