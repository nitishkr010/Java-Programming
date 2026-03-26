import java.util.*;
public class Bubblesort {
    public static void bubblesort(int arr[]){
        for(int turn=0 ;turn<arr.length-1;turn++){
            for(int i=0;i<arr.length-1-turn;i++){
                if(arr[i]>arr[i+1]){
                int temp=arr[i];
                arr[i]=arr[i+1];
                arr[i+1]=temp;
                }

            }

        }
    }
    public static void selectionsort(int arr[]){
    for(int i=0;i<arr.length-1;i++){
        int minPos=i;
        for(int j=i+1;j<arr.length;j++){
            if(arr[minPos]>arr[j]){
                minPos=j;
            }
        }
        int temp=arr[minPos];
        arr[minPos]=arr[i];
        arr[i]=temp;
    }
    }
    public static void printbubblesort(int arr[]){
        for(int j=0;j<arr.length;j++){
            System.out.print(arr[j]+" ");
        }
        System.out.println();
    }
    public static void main(String arg[]){
        int arr[]={5,4,1,3,2};
        selectionsort(arr);
        printbubblesort(arr);
    }
    
}
