import java.awt.Color;
import java.util.concurrent.ThreadLocalRandom;

public class Light {
	protected Color lightColorColor;
	protected String lightColorString;
	private int timeRemaining;
	private int timeBetweenSwitch;
	private final float position;
	private final Color[] ALLOWEDCOLORSCOLORS = {Color.GREEN, Color.YELLOW, Color.RED};
	private final String[] ALLOWEDCOLORSTRINGS = {"GREEN", "YELLOW", "RED"};
			
	public Light (float pos) {
		this.lightColorColor = ALLOWEDCOLORSCOLORS[0] ;
		this.lightColorString = ALLOWEDCOLORSTRINGS[0] ;
		this.timeBetweenSwitch = ThreadLocalRandom.current().nextInt(1000,6000);
		this.timeRemaining = timeBetweenSwitch ;
		this.position = pos;
	}
	
	public Color getLightColor() {
		return lightColorColor;
	}
	
	public String getLightColorString() {
		return lightColorString;
	}
	
	public float getLightPosition() {
		return position;
	}
	
	protected void decreaseTimeRemaining() {
		this.timeRemaining -= 1;
	}
	
	public int getTimeRemaining() {
		return timeRemaining;
	}
	
	public void switchLightColor() {
		this.timeRemaining = timeBetweenSwitch ;
		if(lightColorColor == ALLOWEDCOLORSCOLORS[2]) {
			lightColorColor = ALLOWEDCOLORSCOLORS[0];
			lightColorString = ALLOWEDCOLORSTRINGS[0];
		}
		else if(lightColorColor == ALLOWEDCOLORSCOLORS[1]) {
			lightColorColor = ALLOWEDCOLORSCOLORS[2];
			lightColorString = ALLOWEDCOLORSTRINGS[2];
		}
		else if(lightColorColor == ALLOWEDCOLORSCOLORS[0]) {
			lightColorColor = ALLOWEDCOLORSCOLORS[1];
			lightColorString = ALLOWEDCOLORSTRINGS[1];
		}
		else {
			lightColorColor = ALLOWEDCOLORSCOLORS[0];
			lightColorString = ALLOWEDCOLORSTRINGS[0];
		}
	}
}
