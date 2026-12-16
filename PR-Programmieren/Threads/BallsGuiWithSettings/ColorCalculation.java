package BallsGuiWithSettings;

import javafx.scene.paint.Color;

public class ColorCalculation {
	public static Color getComplementary(Color color){
		double r = Color.WHITE.getRed() - color.getRed();
		double g = Color.WHITE.getGreen() - color.getGreen();
		double b = Color.WHITE.getBlue() - color.getBlue();
		color = new Color(r, g, b, color.getOpacity());
		return color;
	}
}
