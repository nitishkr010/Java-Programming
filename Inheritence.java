class Animals{
    public void eat(){
        System.out.println("eating");
    }
}
class Dog extends Animals{
    public void bark(){
        System.out.println("barking");
    }
}
class Cat extends Animals{
    public void meow(){
        System.out.println("meowing");
    }
}
public class Inheritence {
public static void main(String args[]){
    Cat c = new Cat();
    Dog g =new Dog();
    Animals a =new Animals();
    c.meow();
    c.eat();
    
}    
}
