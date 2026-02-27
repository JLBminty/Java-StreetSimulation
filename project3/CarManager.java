import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

/////////////////////////////////////////
/*
 * July 30, 2024
 * CMSC 335
 * Jordan Burns
 * DESCRIPTION: Manages the creation and the
 * 	states (stop vs go) of cars.
 */
/////////////////////////////////////////

public class CarManager implements Runnable {
	private final ArrayList<Car> cars = new ArrayList<>();

	private final long deltaMilliseconds;
	private boolean paused;

	public CarManager(long deltaMs) {
		this.deltaMilliseconds = deltaMs;
		this.paused = false;
	}

	public ArrayList<Car> getCars() {
		return cars;
	}

	public void add(int adding) {
		int added = 0;
		synchronized (cars) {
			while (added < adding) {
				Car car = new Car(added+1, ThreadLocalRandom.current().nextFloat(8,18));
				cars.add(car);
				added += 1;
			}
		}
	}

	public void stopCar() {
		paused = true;
	}
	
	public void startCar() {
		paused = false;
	}
	
	private void move(boolean pause) {
		if (!pause) {
			synchronized(cars) {
				for(Car car : cars) {
					float newX = car.getCarPosition() + deltaMilliseconds * car.getCarSpeed() /100 ; 
					car.setCarPosition(newX);
					if (car.getCarPosition()>=1200)
					{
						car.setCarPosition(0);
					}
				}
			}
		}
	}
	
	public void resetCarsArray() {
		cars.clear();
	}

	@Override
	public void run() {
		while (true) {
			try {
				move(paused);
				Thread.sleep(deltaMilliseconds);
			} catch (InterruptedException ignored) {
			}
		}
	}

}
