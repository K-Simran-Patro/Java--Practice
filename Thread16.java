//Write a java program using syncronized threads, which demonstrates producer and consumer concept
class Buffer 
{
    private int data;
    private boolean isEmpty = true;
    public synchronized void produce(int value) throws InterruptedException 
	{
        while (!isEmpty)
		{
            wait();
        }
        data = value;
        isEmpty = false;
        System.out.println("Producer produced: " + data);
        notify();
    }
    public synchronized int consume() throws InterruptedException 
	{
        while (isEmpty)
		{
            wait();
        }
        int consumedValue = data;
        isEmpty = true;
        System.out.println("Consumer consumed: " + consumedValue);
        notify();
        return consumedValue;
    }
}
class Producer implements Runnable 
{
    private Buffer buffer;
    public Producer(Buffer buffer) 
	{
        this.buffer = buffer;
    }
    public void run() 
	{
        int value = 0;
        try 
		{
            while (true) 
			{
                buffer.produce(value++);
                Thread.sleep(1000);
            }
        } 
		catch (InterruptedException e) 
		{
            e.printStackTrace();
        }
    }
}
class Consumer implements Runnable 
{
    private Buffer buffer;
    public Consumer(Buffer buffer) 
	{
        this.buffer = buffer;
    }
    public void run() 
	{
        try 
		{
            while (true) 
			{
                buffer.consume();
                Thread.sleep(1000);
            }
        } 
		catch (InterruptedException e) 
		{
            e.printStackTrace();
        }
    }
}
public class Thread16 
{
    public static void main(String[] args) 
	{
        Buffer buffer = new Buffer();
        Thread producerThread = new Thread(new Producer(buffer));
        Thread consumerThread = new Thread(new Consumer(buffer));
        producerThread.start();
        consumerThread.start();
    }
}
