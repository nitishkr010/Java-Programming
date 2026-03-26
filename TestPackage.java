package ooplab2019.mypackage;
import java.io.*;

public class FirstProgram {
   public void myWish()
   {
       System.out.println("welcome to user defined packages");
   }
    
}


package ooplab2019.mypackage;

public class TestPackage {
    public static void main(String args[])
    {
        FirstProgram obj=new FirstProgram();
        obj.myWish();
    }
}


