public class optpower {
    public static int optimizedpwer(int a,int n){
        if(n==0){
            return 1;
        }
        int fan=optimizedpwer(a,n/2)*optimizedpwer(a,n/2);
        if(n%2!=0){
            fan=a*fan;
        }
        return fan;
    }
    public static void main(String arg[]){
        int a=2;
        int n=5;
        System.out.println(optimizedpwer(a,n));
    }
    
}
