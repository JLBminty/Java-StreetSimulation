import java.awt.Color;
import java.util.ArrayList;


/////////////////////////////////////////
/*
 * July 31, 2024
 * CMSC 335
 * Jordan Burns
 * DESCRIPTION: Manages the interaction of
 * 	cars and lights on the road.
 */
/////////////////////////////////////////


public class RoadManager implements Runnable {
	private ArrayList<Car> cars = new ArrayList<>();
	private ArrayList<Light> lights = new ArrayList<>();
	

	private final int width;
	private final int height;
	private final long deltaMilliseconds;

	public RoadManager(int width, int height, long deltaMs, CarManager carManager, LightManager lightManager) {
		this.width = width;
		this.height = height;
		this.deltaMilliseconds = deltaMs;
		cars = carManager.getCars();
		lights = lightManager.getLights();
	}

	public int getWidth() {
		return width;
	}

	public int getHeight() {
		return height;
	}

	private void trafficControl() {
		synchronized(lights) {
			for(Light light : lights) {
				if (light.getLightColor()==Color.RED) {
					synchronized(cars) { 
						for(Car car : cars) {
							if (car.getCarPosition()>light.getLightPosition()-1 && car.getCarPosition()<=light.getLightPosition()) {
								car.stopCar();
							}
						}
					}}
				else if (light.getLightColor()!=Color.RED) {
					synchronized(cars) {
						for(Car car : cars) {
							if (car.getCarPosition()>light.getLightPosition()-1 && car.getCarPosition()<=light.getLightPosition()) {
								car.startCar();
							}
						}
					}
				}
			}
		}
	}

	@Override
	public void run() {
		while (true) {
			try {
				trafficControl(); 
				Thread.sleep(deltaMilliseconds);
			} catch (InterruptedException ignored) {
			}
		}
	}
}
