public class reversenum {
    public static void main(String args[]){
        int n = 1234;
        while(n>0){
            int lastd =n % 10;
            System.out.println(lastd+" ");
            n = n / 10;
        }
        System.out.println();
    }
}