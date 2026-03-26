class Shape{
    public void area(){
        System.out.println("display area of shape");
    }
}
class Triangle extends Shape{
    public void area(int h ,int b){
        System.out.println((1/2)*b*h);
    }
}
public class Single {
 public static void main(String args[]){
    Shape s = new Shape();
    s.area();
 }   
}
