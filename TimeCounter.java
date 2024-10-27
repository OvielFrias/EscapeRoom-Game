import javafx.concurrent.Task;
import javafx.application.Platform;

public class TimeCounter extends Task<Integer>
{


    private long startTime;
    private long endTime;
    private long currentTime;
    private final int timeLimit;
    private int count; 
    private int remainingTime;
    private String taskMessage;
    private int hours;
    private int minutes;
    private int seconds;

    // Constructor
    public TimeCounter(int timeLimit)
    {
        
        System.out.println("Creating TimeCounter Object: ");
        this.timeLimit = timeLimit;
        this.remainingTime = timeLimit;


    }

    
    @Override 
    protected Integer call()
    {   
        System.out.println("IN CALL()");
        while(true)
        {
   
            if(isCancelled()){
                updateMessage("Cancelled");
                break;
            }
            count++;
            remainingTime--;

            // construct message for clock label updates
            if(count >= 3600){
                seconds = count % 60;
                minutes = (count - seconds)/60;
                
                if(minutes >59){
                    int temp = minutes;
                    minutes = minutes %60;
                    hours = (temp - minutes)/60;
                }
            }else if(count >= 60){
                seconds = count % 60;
                minutes = (count - seconds)/60;
                hours = 0;
            }else{
                seconds = count;
                minutes = 0;
                hours = 0;
            }

            String hoursMessage = "";
            String minutesMessage = "";
            String secondsMessage = "";

           
            if(hours >0 && hours < 10){
                hoursMessage = "0"+hours+":";
            }else if(hours >=10){
                hoursMessage = Integer.toString(hours)+":";
            }else{
                hoursMessage = "";
            }

            if(minutes >0 && minutes < 10){
                minutesMessage = "0"+Integer.toString(minutes)+":";
            }else if( minutes >=10){
                minutesMessage = Integer.toString(minutes)+":";
            }else{
                minutesMessage = "00:";
            }

            if(seconds >0 && seconds < 10){
                secondsMessage = "0"+Integer.toString(seconds);
            }else if(seconds >=10){
                secondsMessage = Integer.toString(seconds);
            }else{
                secondsMessage = "00";
            }
            taskMessage = hoursMessage+minutesMessage+secondsMessage;
            updateMessage("TIMER: "+taskMessage);
            updateProgress(count,timeLimit);
            updateValue(remainingTime);
            

            try {
                Thread.sleep(1000l);
            } catch (Exception e) {
                System.out.println(e);
                
            }
        }
    
        return count;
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