import java.util.*;
public class marks {;
    public static void main(String args[]){
        Scanner sc = new Scanner(System .in);
        System.out.println("Enter the math marks");
        float math =sc.nextInt();
        System.out.println("Enter the chemidtry marks");
        float chemistry = sc.nextInt();
        System.out.println("Enter the physics marks");
        float physics =sc.nextInt();
        System.out.println("Enter the pee marks");
        float pee = sc.nextInt();
        float percentage =((math + chemistry +physics + pee )/500.0f)* 100;
        System.out.println("percenage");
        System.out.println(percentage);
    }
    
}
