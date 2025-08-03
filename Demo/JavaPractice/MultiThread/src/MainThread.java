public class MainThread {
    public static void main(String[] args) {
        FirstThread thread1 = new FirstThread();
        SecondThread secondThread = new SecondThread();
        Thread thread2 = new Thread(secondThread);
        thread1.start();
        thread2.start();
    }
}
