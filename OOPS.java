public class OOPS {
    public static void main(String args[]){
         hiran dog=new hiran();
        dog.eat();

    }
    
}
class Animal{
    void eat(){
        System.out.println("Aany thing is eating");
    }
}
    class hiran extends Animal{
        void eat(){
            System.out.println("Eating only grass");
        }
    }

