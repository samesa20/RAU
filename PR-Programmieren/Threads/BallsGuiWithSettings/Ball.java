package BallsGuiWithSettings;

import javafx.application.Platform;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class Ball extends Thread {

	private Canvas panel;
	private int x = 7, xChange = 2;
	private int y = 0, yChange = 3;
	private int diameter = 20;
	private int sleepTime = 20;

	private Color color;
	private String label;

	private final int width, height;

	private boolean keepGoing;
	private boolean isInPause = false;

	private GraphicsContext paper;

	public Ball(Canvas panel) {
		this.panel = panel;
		this.color = Color.RED;
		width = (int) panel.getWidth();
		height = (int) panel.getHeight();

	}

	public void run() {
		keepGoing = true;
		while (keepGoing) {
			Platform.runLater(() -> {
				delete();
				if (!isInPause)
					move();
				bounce();
				draw();
			});
			delay();
		}
		Platform.runLater(() -> delete());
	}

	private void move() {
		x += xChange;
		y += yChange;
	}

	private void bounce() {
		if (x <= 0 || x >= width - this.diameter) {
			xChange = -xChange;
		}

		if (y <= 0 || y >= height - this.diameter) {
			yChange = -yChange;
		}
	}

	private void delay() {
		try {
			sleep(sleepTime);
		} catch (InterruptedException e) {
			return;
		}
	}

	private void draw() {
		paper = panel.getGraphicsContext2D();
		paper.setFill(color);
		paper.fillOval(x, y, diameter, diameter);
		paper.setFill(ColorCalculation.getComplementary(this.color));
		paper.setFont(new Font(12));
		paper.fillText(this.label, x, y + this.diameter / 2);
	}

	private void delete() {
		paper = panel.getGraphicsContext2D();
		paper.setFill(Color.WHITE);
		paper.fillOval(x - 1, y - 1, diameter + 2, diameter + 2);
	}

	public void pleaseStop() {
		keepGoing = false;
	}

	public void setPause(boolean b) {
		this.isInPause = b;
	}

	public boolean getPause() {
		return this.isInPause;
	}

	public int getDiameter() {
		return diameter;
	}

	public void setDiameter(int diameter) {
		this.diameter = diameter;
	}

	public Color getColor() {
		return this.color;
	}

	public void setColor(Color color) {
		this.color = color;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public String getLabel() {
		return this.label;
	}

	public int getSleepTime() {
		return sleepTime;
	}

	public void setSleepTime(int sleepTime) {
		this.sleepTime = sleepTime;
	}

	public int getxChange() {
		return xChange;
	}

	public void setxChange(int xChange) {
		this.xChange = xChange;
	}

	public int getyChange() {
		return yChange;
	}

	public void setyChange(int yChange) {
		this.yChange = yChange;
	}

	public void setBallPriority(int priority) {
		if (priority < Thread.MAX_PRIORITY && priority > Thread.MIN_PRIORITY) {
			this.setPriority(priority);
		}
	}
}
