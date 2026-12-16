package balloon;

import java.awt.Color;
import java.awt.Graphics;

public class Balloon {
	private int x = 50;
	private int y = 50;
	private int diameter = 20;
	private Color color = Color.green; // Default Color
	
	public void moveRight (int numberOfPixel) {
		x = Math.min(x + numberOfPixel, 500 - diameter); // 470 + 15 = 485, 500 - 20 = 480, gibt 480 zurück. 
	}
	
	public void moveLeft (int numberOfPixel) {
		x = Math.max(x - numberOfPixel, 0);
	}
	
	public void moveUp (int numberOfPixel) {
		y = Math.max(y - numberOfPixel, 0);
	}
	
	public void moveDown (int numberOfPixel) {
		y = Math.min(y + numberOfPixel, 500 - diameter);
	}
	
	public void growSize(int changeSize) {
		if(diameter + changeSize <= 250 && x + diameter + changeSize <=500 && y + diameter + changeSize <=500) { //250 für maximale Grösse, && innerhalb der rechten Wand && innerhalb der unteren Wand
			diameter += changeSize;
		}
	}
	
	public void shrinkSize (int changeSize) {
		if(diameter - changeSize >= 1) {
			diameter -= changeSize;
		}
	}
	
	public void display(Graphics paper) {
		paper.setColor(color);
		paper.fillOval(x, y, diameter, diameter);
	}

	public void setColorGreen() {
		color = Color.green;
	}
	
	public void setColorRed() {
		color = Color.red;
	}

	public void setColorBlack() {
		color = Color.black;
	}
}
