

public class Timer 
{


    private long startTime;
    private long endTime;
    private long currentTime;


    // Constructor
    public Timer()
    {
        startTime = System.currentTimeMillis();
        



    }

    public void updateTime()
    {
        currentTime = System.currentTimeMillis() - startTime;
    }

    public long getTime()
    {
        return currentTime;
    }

    public long getTimeInSeconds()
    {
        return currentTime / 1000;
    }
}