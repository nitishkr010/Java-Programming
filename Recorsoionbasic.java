public class Recorsoionbasic {
    //print decreasing number
    public static void PrintDec(int n){
        if(n==1){
        System.out.println(n);
        return;
    }
    System.out.println(n+" ");
    PrintDec(n-1);
    }
    //print increasing number
    public static void PrintInc(int n){
        if(n==1){
            System.out.print(n);
            return;
        }
        PrintInc(n-1);
        System.out.print(n+" ");
    }
    //factorial of any number
    public static int Fact(int n){
        if(n==0){
            return 1;
        }
        int fnm1 = Fact(n-1);
        int fa =n*Fact(n-1);
        return fa;
        }
        //calculate sum of n natural number
        public static int calnsum(int n){
            if(n==1){
                return 1;
            }
            int sfn = calnsum(n-1);
            sfn=n+sfn;
            return sfn;
        }
        //calculate sum of fibbanacci 
        public static int Fibb(int n){
            if(n==1||n==0){
                 return n;
            }
            int snm1=Fibb(n-1);
            int snm2=Fibb(n-2);
            int sm=snm1+snm2;
            return sm;
        }
        //check array is sorted ya not sorted
        public static boolean issorted(int arr[],int i){
            if(i==arr.length-1){
                return true;
            }
            if(arr[i]>arr[i+1]){
                return false;
            }
            return issorted(arr,i+1);
        }
        // first occurence check 
        public static int Firstoocc(int arr[],int key,int i){
            if(i==arr.length){
                return -1;
            }
            if(arr[i]==key){
                return i;
            }
            return Firstoocc(arr,key,i+1);
        }
        //last occurence check
    public static int lastoccer(int arr[],int key,int i){
    if(i==arr.length){
        return -1;
    }
    int isfound = lastoccer(arr,key,i+1);
    if(isfound ==-1 && arr[i]==key){
        return i;
    }    
    return isfound;
}
//calculate power of number
public static int power(int x,int n){
    if(n==0){
        return 1;
    }
//     int xnm1=power(x,n-1);
//     int xn=n*xnm1;
//     return xn;
 
return x* power(x,n-1);
}
    public static void main(String arg[]){
        
       System.out.println(power(2,3));
    }
    
}
