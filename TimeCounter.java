import javafx.concurrent.Task;
// import javafx.application.Platform;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;

//import javax.script.Bindings;

// import java.io.FileNotFoundException;
//import java.lang.classfile.Label;
import javafx.scene.control.Label; 
import javafx.scene.text.Font;
import javafx.beans.binding.Bindings;


public class TimeCounter extends Task<Integer>
{


    // private long startTime;
    // private long endTime;
    // private long currentTime;
    private final int timeLimit;
    private int count; 
    private int remainingTime;
    private String taskMessage;
    private int hours;
    private int minutes;
    private int seconds;
    private boolean countdown;
    private MediaPlayer TickMp, TockMp;
    private int tickTockCount;
    private Label lbl;
    private boolean isItMuted;

    // Constructor
    public TimeCounter(boolean countdown,int timeLimit,Label clockLabel,int prefWidth,int prefHeight,boolean isMuted)
    {
        this.timeLimit = timeLimit;
        this.remainingTime = timeLimit;
        this.countdown = countdown;
        this.isItMuted = isMuted;
        this.tickTockCount = 0;

        lbl = clockLabel;
        lbl.setFont(new Font("Arial",24));
        lbl.setPrefWidth(prefWidth);
        lbl.setPrefHeight(prefHeight);
        


        this.setupTickTock();
        clockLabel.textProperty().bind( Bindings.convert(this.messageProperty()));
    }

    public void setupTickTock(){

        // setup File objects
        File tickFile = new File("resources/Sounds/tick.mp3");
        File tockFile = new File("resources/Sounds/tock.mp3");

        // check that file objects exist
        if (!tickFile.exists()) {
            System.out.println("Music file not found: " + tickFile);
            return;
        }

        if (!tockFile.exists()) {
            System.out.println("Music file not found: " + tockFile);
            return;
        }

        // Load music files 
        try {
            Media tickSound = new Media(tickFile.toURI().toString());
            this.TickMp = new MediaPlayer(tickSound);

            Media tockSound = new Media(tockFile.toURI().toString());
            this.TockMp = new MediaPlayer(tockSound);

        } catch (Exception e) {
            System.out.println("Error loading media file: " + e.getMessage());
        }
    }
    

    @Override 
    protected Integer call()
    {   
        int num = 0;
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
            


            // play either tick or tock
            if(!isItMuted){
                if(tickTockCount % 2 == 0){
                    this.TickMp.play();
                    this.TockMp.stop();
                    
                }else{
                    this.TockMp.play();
                    this.TickMp.stop();
                    
                }
            }

            try {
                Thread.sleep(1010l);
            } catch (Exception e) {
                System.out.println(e);
                
            }

            tickTockCount++;
            updateMessage(taskMessage);
            updateProgress(num,timeLimit);
            updateValue(tickTockCount);
        }
    
        return num;
    }

}