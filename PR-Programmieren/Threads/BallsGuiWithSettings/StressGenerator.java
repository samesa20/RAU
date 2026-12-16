package BallsGuiWithSettings;

import java.util.Random;

public class StressGenerator extends Thread {
	
	private boolean running = true;
	
	public void run(){
		Random rand = new Random();
		while(running){
			float swap = rand.nextFloat() * rand.nextFloat();
			swap = swap / rand.nextFloat();
			swap = swap + rand.nextFloat();
			swap = swap - rand.nextFloat();
			swap = swap % rand.nextInt(100000);
		}
	}

	public void kill() {
		this.running = false;
	}
	
}
