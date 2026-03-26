public class Tilingp {
    public static int Tillingproblem(int n){
        if(n==0||n==1){
            return 1;
        }
        int fnm1=Tillingproblem(n-1);
        int fnm2=Tillingproblem(n-2);
        int totalways=fnm1+fnm2;
        return totalways;
    }
    public static void main(String arg[]){
        System.out.println(Tillingproblem(3));

    }
    
}
