/*Write a JAVA program that creates three threads. First thread displays “Good Morning” every one second, second thread displays “Hello” every two seconds and the third thread displays “Welcome” every three seconds.*/ 
class MessageThread extends Thread 
{
    private String message;
    private int interval;
    public MessageThread(String message, int interval) 
	{
        this.message = message;
        this.interval = interval;
    }
    public void run() 
	{
        try 
		{
            while (true) 
			{
                System.out.println(message);
                Thread.sleep(interval);
            }
        } 
		catch (InterruptedException e) 
		{
            e.printStackTrace();
        }
    }
}
public class Thread17 
{
    public static void main(String[] args) 
	{
        Thread thread1 = new MessageThread("Good Morning", 1000);
        Thread thread2 = new MessageThread("Hello", 2000);
        Thread thread3 = new MessageThread("Welcome", 3000);
        thread1.start();
        thread2.start();
        thread3.start();
    }
}