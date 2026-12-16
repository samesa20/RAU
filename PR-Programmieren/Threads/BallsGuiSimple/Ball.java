package BallsGuiSimple;

import javafx.application.Platform;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Ball extends Thread{
	
	private Canvas panel;
	private int x = 7, xChange = 7;
	private int y = 0, yChange = 2;
	private final int DIAMETER = 10;
	private final int WIDTH = 100, HEIGHT = 100;
	boolean keepGoing;
	
	public Ball(Canvas panel){
		this.panel = panel;
	}
	
	public void run(){
		keepGoing = true;
		while(keepGoing){
			Platform.runLater(() -> {
				move();
				bounce();
				draw();
			});
			delay();
			Platform.runLater(() -> {
				delete();
			});
		}
	}
	
	private void move(){
		x += xChange;
		y += yChange;
	}
	
	private void bounce(){
		if(x <= 0 || x + DIAMETER>= WIDTH){
			xChange = -xChange;
		}
		
		if(y <= 0 || y + DIAMETER>= HEIGHT){
			yChange = -yChange;
		}
	}
	
	private void delay(){
		try{
			sleep(50);
		}catch(InterruptedException e){
			e.printStackTrace();
			return;
		}
	}
	
	private void draw(){
		GraphicsContext paper = panel.getGraphicsContext2D();
		paper.setFill(Color.RED);
		paper.fillOval(x, y, DIAMETER, DIAMETER);
	}
	
	private void delete(){
		GraphicsContext paper = panel.getGraphicsContext2D();
		paper.setFill(Color.WHITE);
		paper.fillOval(x-1, y-1, DIAMETER+2, DIAMETER+2);
	}
	
	public void pleaseStop(){
		keepGoing = false;
	}
}
