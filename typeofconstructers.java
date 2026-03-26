public class typeofconstructers {
    public static void main(String arg[]){
        student s1=new student("Yadav");
        student s2=new student();
        student s3 =new student(123);
    }
            
        }
    class student{
        String name;
        int roll;
        student(String name){
        this.name=name;
        }
        student(){
            System.out.println("no constructer...");
        }
        student(int roll){
            this.roll=roll;
        }
    }

    
    
    


