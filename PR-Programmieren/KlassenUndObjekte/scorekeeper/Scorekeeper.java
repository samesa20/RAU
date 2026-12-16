package scorekeeper;

public class Scorekeeper {
	
	private int score = 0;
	
	public static void main(String[] args) {
		Scorekeeper player1 = new Scorekeeper();
		Scorekeeper player2 = new Scorekeeper();
		
		player1.initialize();
		player2.initialize();
		player1.increase();
		player1.increase();
		player2.increase();
		player1.decrease();
		player2.increase();
		
		player1.showScore(); 
		player2.showScore();
	}
	
	public void initialize() {
		score = 0;
	}
	
	public void increase() {
		score++;
	}
	
	public void decrease() {
		score--;
	}
	
	public void showScore() {
		System.out.println("Score ist: " + score);
	}
}
