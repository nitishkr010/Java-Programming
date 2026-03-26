class MyDaemonThread extends Thread{
    public void run(){
        while(true){
            System.out.println("Daemon thread is running");
            try{
                Thread.sleep(3000);
        }catch(InterruptedException e){
            e.printStackTrace();
        }
    }
}
}
public class demon {
    public static void main(String args[]){
        MyDaemonThread daemonThread = new MyDaemonThread();
        daemonThread.setDaemon(true);
        daemonThread.start();
        System.out.println("main thread is existing");
    }

    
}
