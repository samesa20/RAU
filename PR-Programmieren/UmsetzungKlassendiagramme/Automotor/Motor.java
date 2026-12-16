package Automotor;

public class Motor {
	private Kolbenwelle crankshaft;
	
	public Motor (Kolbenwelle crankshaft) {
		this.crankshaft = crankshaft;
	}
	
	public Kolbenwelle getCrankshaft() {
		return crankshaft;
	}
}
