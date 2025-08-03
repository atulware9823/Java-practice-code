public class FirstThread extends Thread{
    @Override
    public void run() {
        //System.out.println(System.currentTimeMillis());
        System.out.println("Thread class extended thread started");
        int sum = 0;
        for(int i=0; i<1000; i++ ){
            sum += i;
        }
        System.out.println("Sum: "+sum);
        //System.out.println(System.currentTimeMillis());
    }
}
