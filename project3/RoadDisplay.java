import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.List;

import javax.swing.JPanel;

/////////////////////////////////////////
/*
* July 31, 2024
* CMSC 335
* Jordan Burns
* DESCRIPTION: Displays the entire road including
*  cars, lights, and thier corresponding info.
*/
/////////////////////////////////////////

@SuppressWarnings("serial")

public class RoadDisplay extends JPanel {
	private final List<Car> cars;
	private final List<Light> lights;
	private final int roadWidth, roadHeight;
	private final NumberFormat decimalFormat = DecimalFormat.getInstance();
	
	public RoadDisplay(CarManager carManager, LightManager lightManager, RoadManager roadManager) {
		super();
		this.cars = carManager.getCars();
		this.lights = lightManager.getLights();
		this.roadHeight = 200;
		this.roadWidth = 1200;
		decimalFormat.setMaximumFractionDigits(2);
		setMinimumSize(new Dimension(roadWidth, roadHeight));
	}
	
	@Override
	//draw road
	protected void paintComponent(Graphics graphic) {
		super.paintComponent(graphic);
		//offsets are used to center road image on JPanel so: 0 on road = offset on window
		float widthOffset = (getWidth() - roadWidth) / 2f ; 
		float heightOffset = (getHeight() - roadHeight) ;
		graphic.setColor(Color.LIGHT_GRAY);
		graphic.fillRect((int)widthOffset, (int)heightOffset, roadWidth, roadHeight);
		
		synchronized (cars) {
			cars.forEach((car) -> {
				drawCar(car, graphic, widthOffset, heightOffset);
			});
		}
		
		//synchronize the lights
		synchronized (lights) {
			lights.forEach((light) -> {
				drawLight(light, graphic,  widthOffset, heightOffset);
			});
		}
	}
	
	private void drawCar(Car car, Graphics graphic, float widthOffset, float heightOffset) {
		graphic.setColor(car.getCarColor());
		//draw rectangle of the cars' color
		graphic.drawRect((int)(widthOffset + car.getCarPosition()), (int)heightOffset, -20, 20);
		//fill the rectangle
		graphic.fillRect((int)(widthOffset + car.getCarPosition()), (int)heightOffset, -20, 20);
		//place label inside car with id
		graphic.setColor(Color.WHITE);
		graphic.drawString(""+car.getCarID(), (int)(widthOffset + car.getCarPosition())-10, (int)heightOffset+10);
		//place label below car with: id, speed:x.00, position:n, 
		graphic.setColor(Color.BLACK);
		graphic.drawString(""+car.getCarID() + ": Speed = " + decimalFormat.format(car.getCarSpeed()) 
				+", Position = " +(int)car.getCarPosition(), (int)(widthOffset + car.getCarPosition()), 
				(int)heightOffset+24+car.getCarID()*10);
	}
	
	private void drawLight(Light light, Graphics graphic, float widthOffset, float heightOffset) {
		graphic.setColor(light.getLightColor());
		//draw top rectangle of lights' led color
		graphic.drawRect((int)(widthOffset + light.getLightPosition()), (int)heightOffset-20, 10, 20);
		//fill the rectangle
		graphic.fillRect((int)(widthOffset + light.getLightPosition()), (int)heightOffset-20, 10, 20);
		//draw vertical line of the color under the rectangle: marks the intersection stop-line
		graphic.drawLine((int)(widthOffset + light.getLightPosition()), (int)heightOffset-20, (int)(widthOffset + light.getLightPosition()), 
				(int)heightOffset+roadHeight );
		//place label above light with color name (accessibilty for colorblindness)
		graphic.setColor(Color.BLACK);
		graphic.drawString(""+light.getLightColorString(), (int)(widthOffset + light.getLightPosition()), (int)heightOffset-20);
		graphic.drawString(""+ decimalFormat.format(light.getTimeRemaining()/1000.0), (int)(widthOffset + light.getLightPosition()), (int)heightOffset-30);
	}
}
