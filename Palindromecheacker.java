import java.util.*;
public class Palindromecheacker {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string");
        String str = sc.nextLine();
        str=str.toLowerCase().replaceAll("[^a-z0-9]","");
        boolean isPalindrome=true;
        for(int i=0,j=str.length()-1;i<j;j++,i--){
            if(str.charAt(i)!=str.charAt(j)){
                isPalindrome =false;
                break;
            }

            }
        if(isPalindrome){
            System.out.println("the string is palindorme");
        }else{
            System.out.println("The string is not a palindrome");
        }
        }

        }
