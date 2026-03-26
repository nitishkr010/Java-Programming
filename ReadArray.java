import java.util.Scanner;
public class ReadArray {
    public static void main(String args[]){
        Scanner scanner =new Scanner(System.in);
        System.out.println("Enter the size of array ");
        int size = scanner.nextInt();
        int number[]=new int[size];
        System.out.println("Enter "+size+"integers");
        for(int i=0;i<=size;i++){
            System.out.println(number[i]+" ");
        }
        System.out.println("Enter the entegers");
        for(int i=0;i<size;i++){
            System.out.println(number[i]+"");
        }
}
    }

    

