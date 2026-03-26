public class hallorectangal {
    public static void hall_rectangle(int totrow,int totcol){
        for(int i=1;i<=totrow;i++){
            for(int j=1;j<=totcol;j++){
                if(i==1 || i==totrow || j==1 || j==totcol){
                    System.out.println("*");
                }else{
                    System.out.println("");
                }
            
            System.out.println();
            }
        }
    }
    public static void main(String args[]){
        hall_rectangle(4,5);
    }
}
