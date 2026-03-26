class parents{
    void m1(){
        System.out.println("parents methods ");
    }
}
class child extends parents{
    void m2(){
        System.out.println("child methods ");
    }
}
public class singlei{
public static void main(String args[]){
    child obj2= new child();
    obj2.m2();
    obj2.m1();
}
}