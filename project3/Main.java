import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Enumeration;

import javax.swing.AbstractButton;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.Timer;

/////////////////////////////////////////
/*
 * July 30, 2024
 * CMSC 335
 * Jordan Burns
 * DESCRIPTION: Main
 */
/////////////////////////////////////////

@SuppressWarnings("serial")
public class Main extends JFrame {
	
	CarManager carsManager = new CarManager(1L);
	LightManager lightsManager = new LightManager(1L);
	RoadManager roadManager = new RoadManager(1200, 100, 1L, carsManager, lightsManager);
	StopWatch stopWatch = new StopWatch();
	
	Main() {
		super("Car-Traffic Simulation") ;

		new Thread(carsManager).start();
		new Thread(lightsManager).start();
		new Thread(roadManager).start();
		new Thread(stopWatch).start();
		
		RoadDisplay display = new RoadDisplay(carsManager, lightsManager, roadManager);
		
		JTextField timerField = new JTextField();
		timerField.setEditable(false);
		
		Timer animationTimer = new Timer(20, new ActionListener() { 
			@Override
			public void actionPerformed(ActionEvent ignored) {
				display.repaint();
				timerField.setText(stopWatch.getWatchTime());
			}
		});

		setLayout(new BorderLayout());
		
		JPanel controlPanel = new JPanel(new GridLayout(3,1));

		JPanel controlCarRow = new JPanel(new FlowLayout());
		JRadioButton[] carsButtons = new JRadioButton[6];
		carsButtons[0] = new JRadioButton("1");
		carsButtons[0].setSelected(true);
		carsButtons[1] = new JRadioButton("2");
		carsButtons[2] = new JRadioButton("3");
		carsButtons[3] = new JRadioButton("4");
		carsButtons[4] = new JRadioButton("5");
		carsButtons[5] = new JRadioButton("6");
		ButtonGroup g_cars = new ButtonGroup();
		for(JRadioButton carButton : carsButtons) {
			g_cars.add(carButton);
			controlCarRow.add(carButton);
		}

		JPanel controlLightRow = new JPanel(new FlowLayout());
		JRadioButton[] lightsButtons = new JRadioButton[3];
		lightsButtons[0] = new JRadioButton("3");
		lightsButtons[0].setSelected(true);
		lightsButtons[1] = new JRadioButton("4");
		lightsButtons[2] = new JRadioButton("5");
		ButtonGroup g_lights = new ButtonGroup();
		for(JRadioButton lightButton : lightsButtons) {
			g_lights.add(lightButton);
			controlLightRow.add(lightButton);
		}

		JPanel controlSimulationRow = new JPanel(new FlowLayout());
		JButton beginTraffic = new JButton("Begin");
		beginTraffic.setEnabled(true);
		JButton pauseTraffic = new JButton("Pause");
		pauseTraffic.setEnabled(false);
		JButton resumeTraffic = new JButton("Resume");
		resumeTraffic.setEnabled(false);
		JButton endTraffic = new JButton("Stop");
		endTraffic.setEnabled(false);

		beginTraffic.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				carsManager.resetCarsArray();
				lightsManager.resetLightsArray();
				
				stopWatch.resetStopWatch();
				stopWatch.resumeStopWatch();
				animationTimer.start();
				//add desired number of cars (1+) and lights (3+)
				carsManager.add(getSelectedButton(g_cars));
				carsManager.startCar();
				lightsManager.add(getSelectedButton(g_lights));
				lightsManager.resumeLights();
				//enable pause and stop buttons; disable others
				beginTraffic.setEnabled(false);
				resumeTraffic.setEnabled(false);
				pauseTraffic.setEnabled(true);
				endTraffic.setEnabled(true);
			}
		});
		pauseTraffic.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				//freeze timers / animation
				carsManager.stopCar();
				lightsManager.pauseLights();
				stopWatch.pauseStopWatch();
				animationTimer.stop();
				//enable resume and stop buttons; disable others
				beginTraffic.setEnabled(false);
				resumeTraffic.setEnabled(true);
				pauseTraffic.setEnabled(false);
				endTraffic.setEnabled(true);
			}
		});
		resumeTraffic.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				//release frozen animation
				carsManager.startCar();
				lightsManager.resumeLights();
				stopWatch.resumeStopWatch();
				animationTimer.start();
				//enable pause and stop buttons; disable others
				beginTraffic.setEnabled(false);
				resumeTraffic.setEnabled(false);
				pauseTraffic.setEnabled(true);
				endTraffic.setEnabled(true);
			}
		});
		endTraffic.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				//pause thread data until a new one starts
				carsManager.stopCar();
				lightsManager.pauseLights();
				stopWatch.pauseStopWatch();
				animationTimer.stop();				
				//enable begin button; disable others
				beginTraffic.setEnabled(true);
				resumeTraffic.setEnabled(false);
				pauseTraffic.setEnabled(false);
				endTraffic.setEnabled(false);
			}
		});

		controlSimulationRow.add(beginTraffic);
		controlSimulationRow.add(pauseTraffic);
		controlSimulationRow.add(resumeTraffic);
		controlSimulationRow.add(endTraffic);
		
		controlPanel.add(controlCarRow);
		controlPanel.add(controlLightRow);
		controlPanel.add(controlSimulationRow);

		add(controlPanel, BorderLayout.SOUTH);
		add(display, BorderLayout.CENTER);
		add(timerField, BorderLayout.NORTH);

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(new Dimension(1500, 450));
	}
	
	private int getSelectedButton(ButtonGroup group)
	//credit: https://stackoverflow.com/questions/201287/how-do-i-get-which-jradiobutton-is-selected-from-a-buttongroup
	{
		for (Enumeration<AbstractButton> buttons = group.getElements(); 
				buttons.hasMoreElements();) 
		{
			AbstractButton button = buttons.nextElement();
			if (button.isSelected()) {
				return Integer.parseInt(button.getText());
			}
		}	
		return 0;
	}

	public static void main(String[] args) {
		new Main().setVisible(true);
	}
}
