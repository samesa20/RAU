package gui.textfeld.template;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class StringInZahlUmwandeln extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JTextField string1Field, string2Field, resultField;
	private JLabel string1Label, string2Label, resultLabel;
	private JButton plusButton, minusButton;
	
	public static void main(String[] args) {
		StringInZahlUmwandeln stringTemplet = new StringInZahlUmwandeln();
		stringTemplet.start();
	}

	public void start() {
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(250, 250);
		setLayout(new FlowLayout());

		string1Label = new JLabel("Type string1: ");
		add(string1Label);

		string1Field = new JTextField(20);
		add(string1Field);

		string2Label = new JLabel("Type string2: ");
		add(string2Label);

		string2Field = new JTextField(20);
		add(string2Field);

		resultLabel = new JLabel("result is: ");
		add(resultLabel);

		resultField = new JTextField(20);
		resultField.setEnabled(false);
		add(resultField);

		plusButton = new JButton("+");
		add(plusButton);
		plusButton.addActionListener(this);
		
		minusButton = new JButton("-");
		add(minusButton);
		minusButton.addActionListener(this);
		
		setVisible(true);
	}

	public void actionPerformed(ActionEvent event) {
		String result = "";
		if (event.getSource() == plusButton) {
			String string1 = string1Field.getText();
			String string2 = string2Field.getText();
			int number1 = Integer.parseInt(string1);
			int number2 = Integer.parseInt(string2);
			int result1 = number1 + number2;
			result = number1 + " + " + number2 + " = " + result1;
		}else if (event.getSource() == minusButton) {
			String string1 = string1Field.getText();
			String string2 = string2Field.getText();
			int number1 = Integer.parseInt(string1);
			int number2 = Integer.parseInt(string2);
			int result1 = number1 - number2;
			result = number1 + " - " + number2 + " = " + result1;
		}
		
		

		resultField.setText(result);

	}
}
