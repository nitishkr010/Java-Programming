import java.util.*;
public class Recursion{
    public static void towerHello(int n, String src,String helper,String dest){
        if(n==1){
            System.out.println("transfer disk"+ n +"from"+src+"to"+dest);
            return;
        }
        towerHello(n-1,src,dest ,helper);
        System.out.println("transfer disk"+ n +"from"+src+"to"+dest);
towerHello(n-1,helper,src,dest);
        }
    
public static void main(String args[]){
    int n=3;
    towerHello(n,"s","d","s");
}
}