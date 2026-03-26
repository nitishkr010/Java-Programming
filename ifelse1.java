import java.util.*;
public class ifelse1 {
    int a;
    int b;
    int c;
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a");
        int a =sc.nextInt();
        System.out.println("Enter b");
        int b=sc.nextInt();
        System.out.println("Enter c");
        int c=sc.nextInt();
        if(a==b){
           System.out.println("a");

        }else if(a==c){
            System.out.println("n");
        }else{
            System.out.println("d");
        }
    }
}
    

