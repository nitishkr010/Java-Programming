import java.util.Scanner;
public class ScannerExample {
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter any integer");
        int num =scanner.nextInt();
        System.out.println("you intreted\n" +num);
        
        System.out.println("Enter any Double");
        double decimal =scanner.nextDouble();
        System.out.println("you intreted\n" +decimal);
        
        System.out.println("Enter any string");
        String str = scanner.next();
        System.out.println("you intgerted\n" +str);
        
        System.out.println("Enter any boolean");
        boolean ghash =scanner.nextBoolean();
        System.out.println("you intgreted\n"+ghash);
        scanner.close();
    }
    
}
