package dice;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class PlayDice extends JFrame implements ActionListener {

	public static void main(String[] args) {
		PlayDice playDice = new PlayDice();
		playDice.start();
	}

	private static final long serialVersionUID = 1L;
	private final static int WIDTH_PANEL = 200;
	private final static int HEIGHT_PANEL = 150;
	private JButton playButton;
	private JLabel diceLabel1, diceLabel2;

	private Dice dice1;
	private Dice dice2;

	private void start() {
		setTitle("Dice");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(WIDTH_PANEL, HEIGHT_PANEL); // size of JFrame
		setLayout(new GridLayout(3, 1));

		playButton = new JButton("Play");
		add(playButton);
		playButton.addActionListener(this);

		diceLabel1 = new JLabel("First dice: ");
		add(diceLabel1);

		diceLabel2 = new JLabel("Second dice: ");
		add(diceLabel2);

		dice1 = new Dice();
		dice2 = new Dice();

		setVisible(true);
	}

	public void actionPerformed(ActionEvent event) {
		if (event.getSource() == playButton) {

			int diceValue1 = dice1.throwRandomValue();
			int diceValue2 = dice2.throwRandomValue();

			diceLabel1.setText("First dice: " + diceValue1);
			diceLabel2.setText("Second dice: " + diceValue2);
		}
	}
}