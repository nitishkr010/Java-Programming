class MyThread extends Thread{
    public void run(){
        System.out.println("Thread is running");
    }
}
public class howe {
    public static void main(String args[]){
        MyThread Thread1 = new MyThread();
        MyThread Thread2 = new MyThread();
        Thread1.start();
        Thread2.start();

    }
    
}
