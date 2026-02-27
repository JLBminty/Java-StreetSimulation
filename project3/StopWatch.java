import java.text.SimpleDateFormat;
import java.util.Date;

/////////////////////////////////////////
/*
 * August 3, 2024
 * CMSC 335
 * Jordan Burns
 * DESCRIPTION: Thread that handles the simulation
 *  timer at the top (NORTH) of the main JFrame.
 * StopWatch code based off: https://stackoverflow.com/questions/16815724/create-a-count-up-timer-in-java-seconds-and-milliseconds-only
 */
/////////////////////////////////////////

public class StopWatch implements Runnable {

	private boolean paused;
	private String displayedTime;
	private final SimpleDateFormat date = new SimpleDateFormat("mm.ss.SSS");
	private long startTime, pausedDuration, pauseStart;

	public StopWatch() {
		this.displayedTime = "";
		this.pausedDuration = 0;
		this.pauseStart = 0;
		this.paused = true;
		startTime = System.currentTimeMillis();
	}

	private void updateWatch(boolean pause) {
		if(!pause) {
			if(pausedDuration == 0) {
				Date elapsed = new Date(System.currentTimeMillis() - startTime);
				displayedTime = date.format(elapsed);
			}
			else {
				Date elapsed = new Date(System.currentTimeMillis() - startTime - pausedDuration);
				displayedTime = date.format(elapsed);
			}
		}
	}

	public String getWatchTime() {
		return displayedTime;
	}

	public void pauseStopWatch() {
		pauseStart = System.currentTimeMillis();
		paused = true;
	}

	public void resumeStopWatch() {
		if (pauseStart!=0) {
			pausedDuration += (System.currentTimeMillis() - pauseStart);
		}
		paused = false;
	}

	public void resetStopWatch() {
		pausedDuration = 0;
		pauseStart = 0;
		startTime = System.currentTimeMillis();
		paused = true;
	}

	@Override
	public void run() {
		while (true) {
			try {
				updateWatch(paused); 
				Thread.sleep(1L);
			} catch (InterruptedException ignored) {
			}
		}

	}
}
