package gui.textfeld.template;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class GesperrteTextfelder extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JTextField string1Field, string2Field, resultField;
	private JLabel string1Label, string2Label, resultLabel;
	private JButton goButton;
	
	public static void main(String[] args) {
		GesperrteTextfelder stringTemplet = new GesperrteTextfelder();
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

		goButton = new JButton("do it");
		add(goButton);
		goButton.addActionListener(this);
		
		setVisible(true);
	}

	public void actionPerformed(ActionEvent event) {
		String result = "";
		if (event.getSource() == goButton) {
			String string1 = string1Field.getText();
			String string2 = string2Field.getText();
			result = string1 + string2;
		}

		resultField.setText(result);

	}
}
