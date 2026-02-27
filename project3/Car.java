import java.awt.Color;
import java.util.concurrent.ThreadLocalRandom;

/////////////////////////////////////////
/*
* July 30, 2024
* CMSC 335
* Jordan Burns
* DESCRIPTION: Car object that drives on
* 	the RoadDisplay.
*/
/////////////////////////////////////////

public class Car {
	private int id;
	private final float savedSpeed;
	private float speed;
	private final Color color;
	private float position;
	
	public Car(int id, float speed)
	{
		this.id = id;
		this.savedSpeed = speed;
		this.speed = savedSpeed;
		this.color = carColorPicker();
		this.position = 0;
	}
	
	private Color carColorPicker()
	{
		switch (ThreadLocalRandom.current().nextInt(3)) {
		case 0:
			return Color.BLUE;
		case 1:
			return Color.RED;
		case 2:
			return Color.BLACK;
		default:
			return Color.PINK;
		}
	}
	
	public int getCarID() {
		return id;
	}
	
	public Color getCarColor() {
		return color;
	}
	
	public float getCarSpeed() {
		return speed;
	}
	
	public float getCarPosition() {
		return position;
	}
	
	public void stopCar() {
		speed = 0 ;
	}
	
	public void startCar() {
		speed = savedSpeed ;
	}
	
	public void setCarPosition(float x) {
		position = x ;
	}
	
}
