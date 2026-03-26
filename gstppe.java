import java.util.*;
public class gstppe {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        float pen =sc.nextFloat();
        float pencile =sc.nextFloat();
        float eraser =sc.nextFloat();
        float total = pen + pencile + eraser;
        System.out.println("Bill is "+total);
        float newtotal = total +(0.18f*total);
        System.out.println("bill is 18 % tax"+ newtotal); 
    }
    
}
