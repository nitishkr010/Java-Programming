public class yadvover {
    public static void main(String arg[]){
        calculator cal=new calculator();
    System.out.println(cal.sum(2,7));
      System.out.println(cal.tum((float) 0.4,(float) 5.0));
       System.out.println(cal.mum(1,4,5));
    }
    
}

class calculator{
int sum(int a,int b){
return a+b;
}
}
float tum(float a,float b){
    return a+b;
}
int mum(int a,int b,int c){
    return a+b+c;
}

