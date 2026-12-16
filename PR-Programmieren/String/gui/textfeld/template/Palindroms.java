package gui.textfeld.template;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Palindroms extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JTextField string1Field, resultField;
	private JLabel string1Label, resultLabel;
	private JButton goButton;
	
	public static void main(String[] args) {
		Palindroms stringTemplet = new Palindroms();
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
		add(resultField);

		goButton = new JButton("do it");
		add(goButton);
		goButton.addActionListener(this);
		
		setVisible(true);
	}

	public void actionPerformed(ActionEvent event) {
		String result = "";
		if (event.getSource() == goButton) {
			String string1 = string1Field.getText();
			string1 = string1.toLowerCase();
			
			String clean = "";
			for (int i = 0; i < string1.length(); i++) {
				switch (string1.charAt(i)) {
				case '!':
					continue;
				case '.':
					continue;
				case ',':
					continue;
				case '–':
					continue;
				case '-':
					continue;
				case '_':
					continue;
				case ' ':
					continue;
				default:
					clean += string1.charAt(i);
				}
			}
			
			String reversed = "";
			for (int i = clean.length() - 1; i >= 0; i--) {
				reversed += clean.charAt(i);
			}
			
			if (clean.equals(reversed)) {
				result = "is Palindrom";
			} else {
				result = "is not Palindrom";
			}
		}

		resultField.setText(result);

	}
}
