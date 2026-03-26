import java.util.*;
public class Factorialf {
    public static int factorial(int n){
        int f=1;
        for(int i=1;i<=n;i++){
            f=f*i;
        }
        return f;
    }
public static int biocoffi(int n,int r){
    int fact_n=factorial(n);
    int fact_r=factorial(r);
    int fact_nmr=factorial(n-r);
    int biocoffi =fact_n/(fact_r*fact_nmr);
    return biocoffi;
}
    public static void main(String arg[]){
        System.out.println(biocoffi(5,2));
        
    }
    
}
