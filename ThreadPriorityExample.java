class MyThread extends Thread {
 public MyThread(String name) {
 super(name);
 }
 public void run() {
 for (int i = 1; i <= 3; i++) {
 System.out.println(Thread.currentThread().getName() +
 " (Priority: " + Thread.currentThread().getPriority() + ") - Count: " + i);
 try {
 Thread.sleep(500);
 } catch (InterruptedException e) {
 System.out.println(e);
 }
 }
 }
}
public class ThreadPriorityExample {
 public static void main(String[] args) {
 MyThread t1 = new MyThread("Thread-A");
 MyThread t2 = new MyThread("Thread-B");
 MyThread t3 = new MyThread("Thread-C");
 
 t1.setPriority(Thread.MIN_PRIORITY); // Priority 1
 t2.setPriority(Thread.NORM_PRIORITY); // Priority 5
 t3.setPriority(Thread.MAX_PRIORITY); // Priority 10
 
 t1.start();
 t2.start();
 t3.start();
 }
}