import java.util.Scanner;
public class scannerexample1 {
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a integer");
        int num =scanner.nextInt();
        System.out.println("you entered\n"+num);
        System.out.println("enter a double ");
        double data=scanner.nextDouble();
        System.out.println("you entered\n"+data);
        scanner.close();
    }
    
}
