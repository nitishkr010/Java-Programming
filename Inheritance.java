class Animal{
String name;
void eat(){
    System.out.println("eating");
}
class dog extends Animal{
    void swi(){
        System.out.println("Swimming");
    }
}
}
public class Inheritance {
    public static void main(String arg[]){
        Dog D=new Dog();
        //D.eat();
        D.swi();
    }
    
}
