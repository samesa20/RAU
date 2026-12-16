package balloon;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class PlayBalloon extends JFrame implements ActionListener {
	private static final long serialVersionUID = 1L;
	private final static int WIDTH_PANEL = 500;
	private final static int HEIGHT_PANEL = 500;
	private final static int MOVE_STEP = 15;
	private final static int GROW_STEP = 6;
	private JButton moveRightButton, moveLeftButton;
	private JButton moveUpButton, moveDownButton;
	private JButton growSizeButton;
	private JButton shrinkSizeButton;
	private JButton colorGreenButton, colorRedButton, colorBlackButton;
	private JPanel panel;
	private Balloon balloon = new Balloon();

	public static void main(String[] args) {
		PlayBalloon playBallon = new PlayBalloon();
		playBallon.start();
	}
	
	private void start() {
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(WIDTH_PANEL+50,HEIGHT_PANEL+120); // size of JFrame
		setLayout(new FlowLayout());
			
		panel = new JPanel();
		panel.setPreferredSize(new Dimension(WIDTH_PANEL, HEIGHT_PANEL));
		panel.setBackground(Color.white);
		add(panel);
		
		moveRightButton = new JButton("move right");
		add(moveRightButton);
		moveRightButton.addActionListener(this);
		
		moveLeftButton = new JButton("move left");
		add(moveLeftButton);
		moveLeftButton.addActionListener(this);
		
		moveUpButton = new JButton("move up");
		add(moveUpButton);
		moveUpButton.addActionListener(this);
		
		moveDownButton = new JButton("move down");
		add(moveDownButton);
		moveDownButton.addActionListener(this);
					
		growSizeButton = new JButton("grow");
		add(growSizeButton);
		growSizeButton.addActionListener(this);
		
		shrinkSizeButton = new JButton("shrink");
		add(shrinkSizeButton);
		shrinkSizeButton.addActionListener(this);
		
		colorGreenButton = new JButton("color green");
		add(colorGreenButton);
		colorGreenButton.addActionListener(this);
		
		colorRedButton = new JButton("color red");
		add(colorRedButton);
		colorRedButton.addActionListener(this);
		
		colorBlackButton = new JButton("color black");
		add(colorBlackButton);
		colorBlackButton.addActionListener(this);
		
		setVisible(true);
		
		balloon.display(panel.getGraphics());
	}
	
	public void actionPerformed(ActionEvent event) {
		Graphics paper = panel.getGraphics();
		if (event.getSource() == moveRightButton) {
			balloon.moveRight(MOVE_STEP);
			drawBalloon(paper);
		}
		
		if (event.getSource() == moveLeftButton) {
		    balloon.moveLeft(MOVE_STEP);
		    drawBalloon(paper);
		}

		if (event.getSource() == moveUpButton) {
		    balloon.moveUp(MOVE_STEP);
		    drawBalloon(paper);
		}

		if (event.getSource() == moveDownButton) {
		    balloon.moveDown(MOVE_STEP);
		    drawBalloon(paper);
		}
		
		if (event.getSource() == growSizeButton) {
			balloon.growSize(GROW_STEP);
			drawBalloon(paper);
		}
		
		if (event.getSource() == shrinkSizeButton) {
			balloon.shrinkSize(GROW_STEP);
			drawBalloon(paper);
		}
		
		if (event.getSource() == colorGreenButton) {
			balloon.setColorGreen();
			drawBalloon(paper);
		}
		
		if (event.getSource() == colorRedButton) {
			balloon.setColorRed();
			drawBalloon(paper);
		}
		
		if (event.getSource() == colorBlackButton) {
			balloon.setColorBlack();
			drawBalloon(paper);
		}	
	}
	
	private void drawBalloon(Graphics paper) {
		paper.setColor(Color.white);
		paper.fillRect(0, 0, WIDTH_PANEL ,HEIGHT_PANEL);
		balloon.display(paper);
	}

}
