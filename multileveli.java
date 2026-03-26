class parents{
    void m1(){
        System.out.println("parents class ");
    }
}
class child extends parents{
    void m2(){
        System.out.println("child class");
    }
}
class sub_child extends child{
    void m3(){
        System.out.println("sub_class");
    }
}
class new_child extends sub_child{
    void m4(){
        System.out.println("hfhffihifooiej");
                
    }
}
public class multileveli {
 public static void main(String args[]){
    new_child obj3= new new_child();
    obj3.m1();
    obj3.m2();
    obj3.m3();
    obj3.m4();
 }
}
