class MyRunnable implements Runnable{
    @Override
    public void run(){
        System.out.println("이 코드는 별도의 스레드에서 실행됩니다");
    }
}

public class Lamda {
    public static void main(String[] args) {
        Runnable myRunnable = new MyRunnable();
        Thread thread1 = new Thread(myRunnable);
        thread1.start();

        Runnable lambdaRunnable = () -> System.out.println("안녕");
        
        Thread thread2 = new Thread(lambdaRunnable);
        thread2.start();

    }
}
