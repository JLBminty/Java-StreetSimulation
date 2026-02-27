import java.util.ArrayList;

/////////////////////////////////////////
/*
 * July 31, 2024
 * CMSC 335
 * Jordan Burns
 * DESCRIPTION: Manages the creation and the
 * 	states (green/yellow vs red) of lights.
 */
/////////////////////////////////////////

public class LightManager implements Runnable {
	private final ArrayList<Light> lights = new ArrayList<>();

	private final long deltaMilliseconds;
	private boolean paused;

	public LightManager(long deltaMs) {
		this.deltaMilliseconds = deltaMs;
		this.paused = false;
	}

	public ArrayList<Light> getLights() {
		return lights;
	}

	private void colorControl(boolean pause) {
		if(!pause) {
			synchronized(lights) {
				for (Light light : lights) {
					light.decreaseTimeRemaining();
					if(light.getTimeRemaining()==0) {
						light.switchLightColor();
					}
				}
			}
		}
	}
	
	public void pauseLights() {
		paused = true;
	}
	
	public void resumeLights() {
		paused = false;
	}

	public void add(int adding) {
		int added = 0;
		synchronized (lights) {
			while (added < adding) {
				Light light = new Light((added+1)*200);//adds light at position x
				lights.add(light);
				added += 1;
			}
		}
	}

	public void resetLightsArray() {
		lights.clear();
	}
	
	@Override
	public void run() {
		while (true) {
			try {
				colorControl(paused);
				Thread.sleep(deltaMilliseconds);
			} catch (InterruptedException ignored) {
			}
		}
	}

}
