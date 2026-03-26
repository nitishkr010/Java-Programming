class Animal{
    void eat(){
        System.out.println("eating");
    }
}
    class Dog extends Animal{
        void bark(){
            System.out.println("barking");
        }
    }
    class BabyDog extends Dog{
        void weep(){
            System.out.println("wipping");
        }
    }
public class inheritanc2 {
    public static void main(String args[]){
        Dog d =new Dog();
    
        //d.eat();
       // d.bark();
    
    }
    
}
