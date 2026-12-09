// public class threads {

//     private static final Object lock = new Object();
//     private static int turn = 1;   // 1 = Thread-1's turn, 2 = Thread-2's turn

//     public static void main(String[] args) {

//         Thread t1 = new Thread(() -> {
//             while (true) {
//                 synchronized (lock) {
//                     while (turn != 1) {
//                         try {
//                             lock.wait();
//                         } catch (InterruptedException e) {
//                             return;
//                         }
//                     }
//                     System.out.println("Thread 1 is running");
//                     turn = 2;
//                     lock.notifyAll();
//                 }
//                 sleep(500);
//             }
//         }, "Thread-1");

//         Thread t2 = new Thread(() -> {
//             while (true) {
//                 synchronized (lock) {
//                     while (turn != 2) {
//                         try {
//                             lock.wait();
//                         } catch (InterruptedException e) {
//                             return;
//                         }
//                     }
//                     System.out.println("Thread 2 is running");
//                     turn = 1;
//                     lock.notifyAll();
//                 }
//                 sleep(500);
//             }
//         }, "Thread-2");

//         t1.start();
//         t2.start();
//     }

//     private static void sleep(long ms) {
//         try {
//             Thread.sleep(ms);
//         } catch (InterruptedException e) {
//             Thread.currentThread().interrupt();
//         }
//     }
// }

public class Main{
    public static void main(String [] args){
        Thread t1 = new Thread(()->{
            for(int i=0;i<=5;i++){
                System.out.println("Thread 1:"+i);
            }
        });
        Thread t2 = new Thread(()->{
            for(int i=0;i<=5;i++){
                System.out.println("Thread 2:"+i);
            }
        });

        t1.start();
        t2.start();
    }
}