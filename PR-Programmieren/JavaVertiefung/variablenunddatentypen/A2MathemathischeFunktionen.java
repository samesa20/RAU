package variablenunddatentypen;

import java.lang.Math;

public class A2MathemathischeFunktionen {
	public static void main(String[] args) {
		
		double maxSinCos = Math.max(Math.sin(0.1), Math.cos(0.8));
		System.out.println("Maximum von sin(0.1) und cos(0.8) : " + maxSinCos);
		
		double a = 15.0;
		double b = 15.5;
		double c = -15.0;
		
		double minValue = Math.min(a,  Math.min(b, c));
		System.out.println("Minimum ist " + minValue);
	}
}