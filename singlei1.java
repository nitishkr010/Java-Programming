import java.util.*;
class animal{
    void eat(){
        System.out.println("Eating");
    }
}
class Dog extends animal{
    void bark(){
        System.out.println("barling");
    }
}
class Cat extends Dog{
    void meou(){
        System.out.println("meouing");
    }
}


public class singlei1 {
    public static void main(String args[]){
        Cat c=new Cat();
        c.meou();
    }
    
}
