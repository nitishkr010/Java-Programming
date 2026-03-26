import java.util.Scanner;
public class ScannerExample2 {
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the integer data...");
        int num = scanner.nextInt();
        System.out.println("you are entered\n"+num);

        System.out.println("Enter the boolean value");
        boolean num2 =scanner.nextBoolean();
        System.out.println("you are a entered \n"+num2);

        System.out.println("enter the string value");
        String str = scanner.next();
        System.out.println("you are entered \n"+str);
        
        System.out.println("Enter the double data");
        double data =scanner.nextDouble();
        System.out.println("you are entred\n"+data);
        scanner.close();
    }
    
}
