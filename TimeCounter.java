import java.io.File;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.concurrent.Task;
import javafx.scene.control.Label;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.text.Font;

/**
 * Counts time on a background thread and shows it in a label.
 * In countdown mode it stops at 00:00 and runs the "time up" callback.
 */
public class TimeCounter extends Task<Integer>
{
    /** Tick-tock sound plays once the countdown is this close to zero. */
    public static final int TICK_WARNING_SECONDS = 30;

    private final int timeLimit;
    private volatile int count;
    private volatile int remainingTime;
    private boolean countdown;
    private MediaPlayer tickMp, tockMp;
    private int tickTockCount;
    private Label lbl;
    private boolean isItMuted;
    private Runnable onTimeUp;
    private long tickMillis = 1000;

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

        // show the starting time right away
        updateMessage(format(countdown ? timeLimit : 0));
        if (!isMuted) {
            this.setupTickTock();
        }
        clockLabel.textProperty().bind(Bindings.convert(this.messageProperty()));
    }

    public void setOnTimeUp(Runnable onTimeUp) {
        this.onTimeUp = onTimeUp;
    }

    /** Lets tests run the clock faster than real time. */
    void setTickMillis(long tickMillis) {
        this.tickMillis = tickMillis;
    }

    public int getElapsedSeconds() {
        return count;
    }

    public int getRemainingSeconds() {
        return Math.max(0, remainingTime);
    }

    public void setupTickTock(){
        File tickFile = Assets.file("Sounds/tick.mp3");
        File tockFile = Assets.file("Sounds/tock.mp3");

        if (!tickFile.exists() || !tockFile.exists()) {
            System.out.println("Tick/tock sound not found, clock will be silent.");
            return;
        }

        try {
            tickMp = new MediaPlayer(new Media(tickFile.toURI().toString()));
            tockMp = new MediaPlayer(new Media(tockFile.toURI().toString()));
        } catch (Exception e) {
            System.out.println("Error loading media file: " + e.getMessage());
            tickMp = null;
            tockMp = null;
        }
    }

    /** Formats seconds as MM:SS (or HH:MM:SS past an hour). */
    public String format(int num) {
        num = Math.max(0, num);
        int hours = num / 3600;
        int minutes = (num % 3600) / 60;
        int seconds = num % 60;
        String time = hours > 0
                ? String.format("%02d:%02d:%02d", hours, minutes, seconds)
                : String.format("%02d:%02d", minutes, seconds);
        return (countdown ? "COUNTDOWN: " : "TIMER: ") + time;
    }

    @Override
    protected Integer call()
    {
        while (!isCancelled())
        {
            try {
                Thread.sleep(tickMillis);
            } catch (InterruptedException e) {
                if (isCancelled()) {
                    break;
                }
            }
            if (isCancelled()) {
                break;
            }

            count++;
            remainingTime--;
            int num = countdown ? remainingTime : count;
            updateMessage(format(num));
            updateProgress(count, timeLimit);

            // play tick or tock when time is almost up
            if (countdown && !isItMuted && remainingTime <= TICK_WARNING_SECONDS && remainingTime > 0) {
                playTickTock();
            }

            if (countdown && remainingTime <= 0) {
                if (onTimeUp != null) {
                    Platform.runLater(onTimeUp);
                }
                break;
            }
        }
        stopSounds();
        return count;
    }

    private void playTickTock() {
        if (tickMp == null || tockMp == null) {
            return;
        }
        if (tickTockCount % 2 == 0) {
            tockMp.stop();
            tickMp.stop();
            tickMp.play();
        } else {
            tickMp.stop();
            tockMp.stop();
            tockMp.play();
        }
        tickTockCount++;
    }

    private void stopSounds() {
        if (tickMp != null) {
            tickMp.stop();
            tickMp.dispose();
            tickMp = null;
        }
        if (tockMp != null) {
            tockMp.stop();
            tockMp.dispose();
            tockMp = null;
        }
    }
}
