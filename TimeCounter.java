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
    private boolean countdown;

    // Constructor
    public TimeCounter(boolean countdown,int timeLimit)
    {
        
        System.out.println("Creating TimeCounter Object: ");
        this.timeLimit = timeLimit;
        this.remainingTime = timeLimit;
        this.countdown = countdown;

    }

    
    @Override 
    protected Integer call()
    {   int num = 0;
        System.out.println("IN CALL()");
        while(true)
        {
            if(isCancelled()){
                updateMessage("Cancelled");
                break;
            }
            count++;
            remainingTime--;

            
            if(countdown==true){
                num = remainingTime;
            }else{
                num = count;
            }
            
            // calculate hours, minutes, and seconds
            if(num >= 3600){
                seconds = num % 60;
                minutes = (num - seconds)/60;
                
                if(minutes >59){
                    int temp = minutes;
                    minutes = minutes %60;
                    hours = (temp - minutes)/60;
                }
            }else if(num >= 60){
                seconds = num % 60;
                minutes = (num - seconds)/60;
                hours = 0;
            }else{
                seconds = num;
                minutes = 0;
                hours = 0;
            }

            // blank strings to create final message
            String hoursMessage = "";
            String minutesMessage = "";
            String secondsMessage = "";

           // Put together each part of the message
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
            // update message
            if(countdown==false){
                taskMessage = "TIMER: "+hoursMessage+minutesMessage+secondsMessage;
            }else{
                taskMessage = "COUNTDOWN: "+hoursMessage+minutesMessage+secondsMessage;
            }
            
            updateMessage(taskMessage);
            updateProgress(num,timeLimit);
            updateValue(remainingTime);
            
            try {
                Thread.sleep(1000l);
            } catch (Exception e) {
                System.out.println(e);
                
            }
        }
    
        return num;
    }

}