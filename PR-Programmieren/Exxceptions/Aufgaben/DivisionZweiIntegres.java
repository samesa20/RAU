package Aufgaben;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class DivisionZweiIntegres extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JTextField string1Field, string2Field, resultField;
	private JLabel string1Label, string2Label, resultLabel;
	private JButton goButton;
	
	public static void main(String[] args) {
		DivisionZweiIntegres stringTemplet = new DivisionZweiIntegres();
		stringTemplet.start();
	}

	private void start() {
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(215, 250);
		setLayout(new FlowLayout());

		string1Label = new JLabel("1. Zahl: ");
		add(string1Label);

		string1Field = new JTextField(20);
		add(string1Field);
		
		string2Label = new JLabel("2. Zahl: ");
		add(string2Label);

		string2Field = new JTextField(20);
		add(string2Field);

		resultLabel = new JLabel("Quotient: ");
		add(resultLabel);

		resultField = new JTextField(20);
		resultField.setEnabled(false);
		add(resultField);

		goButton = new JButton("/");
		add(goButton);
		goButton.addActionListener(this);
		
		setVisible(true);
	}

	public void actionPerformed(ActionEvent event) {
		int result = 0;
		if (event.getSource() == goButton) {
			try {
				String string1 = string1Field.getText();
				String string2 = string2Field.getText();
				int number1 = Integer.parseInt(string1);
				int number2 = Integer.parseInt(string2);
				result = number1 / number2;
				
				resultField.setText(String.valueOf(result));
			} catch (NumberFormatException e) {
				resultField.setText("Fehler! Nur Ganzzahlen eingeben!!!!");
			} catch (ArithmeticException e) {
				resultField.setText("Fehler! Dividieren durch 0 geht nicht!");
			}
		}
	}
}

