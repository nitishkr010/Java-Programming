class parent{
    void m1(){
        System.out.println("parents ");
    }
}
class child1 extends parent{
    void m2(){
        System.out.println("child1");
    }
}
class child2 extends parent{
    void m3(){
        System.out.println("child2");
    }
}
class child3 extends parent{
    void m4(){
        System.out.println("child3");
    }
}
public class hirarchial {
 public static void main(String args[]){
    child1 obj= new child1();
     child2 obj1= new child2();
      child3 obj2= new child3();
    obj.m1();
    obj.m2();
    obj1.m3();
    obj2.m4();
    
 }   
}
