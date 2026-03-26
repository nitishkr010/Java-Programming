public class vargsExample{
    public static void main(String args[]){
        printNumbers(1,2,3,4,5);
        printNumbers(6,7,8,9);
    }
    public  static void printNumbers(int numbers){
        System.out.println("numbers:");
        for(int number : numbers){
            System.out.println(number+" ");
        }
        System.out.println();
        }
    } 
    
