import java.util.*;
public class ofThree {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the three number");
        double num1 =sc.nextDouble();
        double num2=sc.nextInt();
        double num3=sc.nextInt();
double greatest =num1;
if(num2<greatest){
    greatest=num2;
}
if(num3<greatest){
    greatest=num3;
}
System.out.println("the greatest numbr"+greatest);
    }
}
