import java.util.*;
class A{
    int a; double b; String s;
    A(){
        a=123;b=435.00;s="NITish";
    }
    A(int x){
        x=a;
    }
    A(double x,String s){
        x=b;s=s;
    }
}
public class n {
    public static void main(String args[]){
        A r1=new A();
        A r2=new A( 0000);
        A r3 =new A(8888.0,"yadav");
        System.out.println(r1.a+" ");
        //System.out.println(r2.a,r2.b,r2.s+"");
        System.out.println();
        }
    
}
