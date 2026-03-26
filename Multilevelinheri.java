class Animal{
    void eat(){
        System.out.println("eating");
    }
    void weep(){
        System.out.println("weeping");
    }
    class dog extends Animal{
        void eat(){
            System.out.println("dog is eating ");
        }
        class Doggy extends dog{
            void eat(){
                System.out.println("doggy is eating");
            }
        }
    }
public class Multilevelinheri {
    public static void main(String arg[]){
         Doggy din =new Doggy();
        din.eat();
    }
    
}}
