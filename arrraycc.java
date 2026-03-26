import java.util.*;
public class arrraycc {
    public static void main(String arg[]){
        int marks[]=new int[100];
        Scanner sc = new Scanner(System.in);
        marks[0]=sc.nextInt();
        marks[1]=sc.nextInt();
        marks[2]=sc.nextInt();
        marks[3]=sc.nextInt();
        marks[4]=sc.nextInt();
        marks[5]=sc.nextInt();
        System.out.println("phy: "+marks[0]);
        System.out.println("math: "+marks[1]);
        System.out.println("chem: "+marks[2]); 
        System.out.println("biology: "+marks[3]);
        System.out.println("hindi: "+marks[4]);
        System.out.println("english: "+marks[5]);       
    }
    
}
