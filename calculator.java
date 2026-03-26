import java.util.*;
public class calculator {
public static void main(String args[]){
    int a,b,c,chh;    
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter number of a=");
    a=sc.nextInt();
    System.out.println("Enter the number of b=");
    b=sc.nextInt();
    System.out.println("press switch");
    chh=sc.nextInt();
    switch(chh){
        case 1: c=a+b;
        System.out.println("addition\n"+ c);
        break;
        case 2: c=a-b;
        System.out.println("subtraction\n"+ c);
        break;
        case 3: c=a/b;
        System.out.println("division\n"+ c);
        break;
        case 4: c=a*b;
        System.out.println("Multiply\n"+ c);
        break;
        case 5: c=a%b;
        System.out.println("remender\n"+ c);
        break;
        default:
        System.out.println("default");
    }
    }
    }

    
    

 

