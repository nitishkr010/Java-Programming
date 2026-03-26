
public class VargsExample {
    public static void main(String args[]){
printNumber(1,2,3,4,5);
printNumber(2,4,4,4);
    }
public static void printNumber(int...number){
    System.out.println("Numbers");
    for(int numbers:number){
        System.out.println(number +" ");
    }
    System.out.println();
}
    }

