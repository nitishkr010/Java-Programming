import java.util.*;
public class ifelsep1 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        byte m1,m2,m3,m4;
        System.out.println("Enter the physics marks");
        m1 = sc.nextByte();
        
        System.out.println("Enter the che marks");
        m2 = sc.nextByte();

        System.out.println("Enter the math marks ");
        m3 =sc.nextByte();

        System.out.println("Enter the biology marks");
        m4 =sc.nextByte();
        float avg =(m1 + m2 + m3 + m4)/3.0f;
        if(avg>=40 && m1>=33 && m2>=33  &&m3>=33 && m4>=33){
            System.out.println("very enteligence boy and the promoted");
        }else{
            System.out.println("very looser and bad marks student");
        }

        }
    }
    

