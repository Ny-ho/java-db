class MyThread extends Thread {
    int num;
    MyThread(int n) { num = n; }

    public void run() {
        if(num % 2 == 0)
            System.out.println(num + " is Even");
        else
            System.out.println(num + " is Odd");
    }
}

public class MultiThreadDemo {
    public static void main(String[] args) {
        MyThread t1 = new MyThread(10);
        MyThread t2 = new MyThread(15);

        t1.start(); // runs in parallel
        t2.start();
    }
}
