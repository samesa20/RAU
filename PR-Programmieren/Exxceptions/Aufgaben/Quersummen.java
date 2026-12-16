package Aufgaben;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Quersummen extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JTextField string1Field, resultField;
	private JLabel string1Label, resultLabel;
	private JButton goButton;
	
	public static void main(String[] args) {
		Quersummen stringTemplet = new Quersummen();
		stringTemplet.start();
	}

	private void start() {
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(250, 250);
		setLayout(new FlowLayout());

		string1Label = new JLabel("Type string1: ");
		add(string1Label);

		string1Field = new JTextField(20);
		add(string1Field);


		resultLabel = new JLabel("result is: ");
		add(resultLabel);

		resultField = new JTextField(20);
		resultField.setEnabled(false);
		add(resultField);

		goButton = new JButton("do it");
		add(goButton);
		goButton.addActionListener(this);
		
		setVisible(true);
	}

	public void actionPerformed(ActionEvent event) {
		if (event.getSource() == goButton) {
			String string1 = string1Field.getText();
			int sum = 0;
			String calculation = "";
			
			try{
				Integer.parseInt(string1);
				
				for (int i = 0; i < string1.length(); i++) {
					char numberChar = string1.charAt(i);
					int number = Character.getNumericValue(numberChar);
					sum += number;
					
					calculation += number;
				
					if(i < string1.length() -1) {
						calculation += "+";
					}
				}
				resultField.setText(calculation + " = " + sum);
			} catch (NumberFormatException e) {
				resultField.setText("Geben Sie ganze Zahlen");
			}
			
		}
	}
}
