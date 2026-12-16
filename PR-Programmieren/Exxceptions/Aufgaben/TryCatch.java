package Aufgaben;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TryCatch extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JTextField string1Field, resultField;
	private JLabel string1Label, resultLabel;
	private JButton goButton;
	
	public static void main(String[] args) {
		TryCatch stringTemplet = new TryCatch();
		stringTemplet.start();
	}

	private void start() {
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(230, 250);
		setLayout(new FlowLayout());

		string1Label = new JLabel("Zahl: ");
		add(string1Label);

		string1Field = new JTextField(20);
		add(string1Field);

		resultLabel = new JLabel("Doppelter Wert: ");
		add(resultLabel);

		resultField = new JTextField(20);
		resultField.setEnabled(false);
		add(resultField);

		goButton = new JButton("Verdoppeln");
		add(goButton);
		goButton.addActionListener(this);
		
		setVisible(true);
	}

	public void actionPerformed(ActionEvent event) {
		if (event.getSource() == goButton) {
			try {
				String string1 = string1Field.getText();
				int number = Integer.parseInt(string1);
				int result = number * 2;
				
				resultField.setText(String.valueOf(result));
			} catch (NumberFormatException e){
				resultField.setText("Nochmal versuchen!!!");
			}
		}
	}
}

