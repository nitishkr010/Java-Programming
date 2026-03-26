public class oopsa {
    public static void main(String args[]){
        horse h=new horse();
        h.eat();
        h.walk();
        chiken c =new chiken();
        c.walk();

    }
    
}
 abstract class Animal{
    void eat(){
        System.out.println("eating");
    }
    abstract void walk();
 }
 class horse extends Animal{
    void walk(){
        System.out.println("walking on the field horse walkin in the four legs");
    }
 }
 class chiken extends Animal{
    void walk(){
        System.out.println("the chiken run on the two legs");
    }
 }