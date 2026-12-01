public class Main {
    public static void main(String[] args) {
        

    Thread t1 =new Thread(()->{
        System.out.println("1");
    });
    Thread t2 =new Thread(()->{
        System.out.println("2");
    });
    Thread t3 =new Thread(()->{
        System.out.println("3");
    });
    t1.getPriority();

    t1.start();
    t2.start();
    t3.start();
    System.out.println("4");//this thread has the first priority
    
}
}
