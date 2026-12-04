import java.awt.EventQueue;
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener; 

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JButton;

public class Calculette {
	
	int operation = 0; // 1:+, 2:-, 3:/, 4:*

	private JFrame frame;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JButton btnNewButton_1;
	private JButton btnNewButton_2;
	private JButton btnNewButton_3;
	private JButton btnNewButton_4;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Calculette window = new Calculette();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Calculette() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		textField = new JTextField();
		textField.setBounds(10, 86, 86, 20);
		frame.getContentPane().add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setBounds(130, 86, 86, 20);
		frame.getContentPane().add(textField_1);
		textField_1.setColumns(10);
		
		textField_2 = new JTextField();
		textField_2.setBounds(338, 86, 86, 20);
		frame.getContentPane().add(textField_2);
		textField_2.setColumns(10);
		
		
		JButton btnNewButton = new JButton("=");
		btnNewButton.setBounds(239, 85, 89, 23);
		frame.getContentPane().add(btnNewButton);
		
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int n1 = Integer.parseInt(textField.getText());
				int n2 = Integer.parseInt(textField_1.getText());
				int resultat = 0;
				
				if (operation == 1) resultat = n1 + n2;
				if (operation == 2) resultat = n1 - n2;
				if (operation == 3) resultat = n1 / n2;
				if (operation == 4) resultat = n1 * n2;

				textField_2.setText(String.valueOf(resultat));
			}
		});
		
		btnNewButton_1 = new JButton("+");
		btnNewButton_1.setBounds(66, 52, 89, 23);
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) { operation = 1; }
		});
		frame.getContentPane().add(btnNewButton_1);
		
		btnNewButton_2 = new JButton("-");
		btnNewButton_2.setBounds(67, 117, 89, 23);
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) { operation = 2; }
		});
		frame.getContentPane().add(btnNewButton_2);
		
		btnNewButton_3 = new JButton("*");
		btnNewButton_3.setBounds(66, 144, 89, 23);
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) { operation = 4; }
		});
		frame.getContentPane().add(btnNewButton_3);
		
		btnNewButton_4 = new JButton("/");
		btnNewButton_4.setBounds(67, 178, 89, 23);
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) { operation = 3; }
		});
		frame.getContentPane().add(btnNewButton_4);
	}
}
